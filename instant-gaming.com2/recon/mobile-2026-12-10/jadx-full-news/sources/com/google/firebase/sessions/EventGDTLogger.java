package com.google.firebase.sessions;

import com.google.firebase.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class EventGDTLogger implements EventGDTLoggerInterface {
    private static final String AQS_LOG_SOURCE = "FIREBASE_APPQUALITY_SESSION";
    public static final Companion Companion = new Companion(null);
    private final Provider<v4.i> transportFactoryProvider;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        private Companion() {
        }
    }

    public EventGDTLogger(Provider<v4.i> transportFactoryProvider) {
        kotlin.jvm.internal.k.f(transportFactoryProvider, "transportFactoryProvider");
        this.transportFactoryProvider = transportFactoryProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] encode(SessionEvent sessionEvent) {
        String strEncode = SessionEvents.INSTANCE.getSESSION_EVENT_ENCODER$com_google_firebase_firebase_sessions().encode(sessionEvent);
        kotlin.jvm.internal.k.e(strEncode, "encode(...)");
        sessionEvent.getEventType().name();
        byte[] bytes = strEncode.getBytes(u8.a.f17662b);
        kotlin.jvm.internal.k.e(bytes, "getBytes(...)");
        return bytes;
    }

    @Override // com.google.firebase.sessions.EventGDTLoggerInterface
    public void log(SessionEvent sessionEvent) {
        kotlin.jvm.internal.k.f(sessionEvent, "sessionEvent");
        this.transportFactoryProvider.get().a(AQS_LOG_SOURCE, SessionEvent.class, v4.c.b("json"), new v4.g() { // from class: com.google.firebase.sessions.a
            @Override // v4.g
            public final Object apply(Object obj) {
                return this.f12165a.encode((SessionEvent) obj);
            }
        }).a(v4.d.f(sessionEvent));
    }
}
