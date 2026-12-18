package com.google.firebase.sessions;

import h9.t;
import h9.y;
import java.util.Map;
import kotlinx.serialization.UnknownFieldException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class SessionData$$serializer implements h9.f {
    public static final SessionData$$serializer INSTANCE;
    private static final f9.d descriptor;

    static {
        SessionData$$serializer sessionData$$serializer = new SessionData$$serializer();
        INSTANCE = sessionData$$serializer;
        t tVar = new t("com.google.firebase.sessions.SessionData", sessionData$$serializer, 3);
        tVar.p("sessionDetails", false);
        tVar.p("backgroundTime", true);
        tVar.p("processDataMap", true);
        descriptor = tVar;
    }

    private SessionData$$serializer() {
    }

    @Override // h9.f
    public final d9.b[] childSerializers() {
        return new d9.b[]{SessionDetails$$serializer.INSTANCE, e9.a.a(Time$$serializer.INSTANCE), e9.a.a((d9.b) SessionData.$childSerializers[2].getValue())};
    }

    @Override // d9.a
    public final SessionData deserialize(g9.e decoder) {
        int i10;
        SessionDetails sessionDetails;
        Time time;
        Map map;
        kotlin.jvm.internal.k.f(decoder, "decoder");
        f9.d dVar = descriptor;
        g9.c cVarA = decoder.a(dVar);
        z7.f[] fVarArr = SessionData.$childSerializers;
        SessionDetails sessionDetails2 = null;
        if (cVarA.o()) {
            SessionDetails sessionDetails3 = (SessionDetails) cVarA.f(dVar, 0, SessionDetails$$serializer.INSTANCE, null);
            Time time2 = (Time) cVarA.j(dVar, 1, Time$$serializer.INSTANCE, null);
            map = (Map) cVarA.j(dVar, 2, (d9.a) fVarArr[2].getValue(), null);
            sessionDetails = sessionDetails3;
            i10 = 7;
            time = time2;
        } else {
            boolean z10 = true;
            int i11 = 0;
            Time time3 = null;
            Map map2 = null;
            while (z10) {
                int iD = cVarA.d(dVar);
                if (iD == -1) {
                    z10 = false;
                } else if (iD == 0) {
                    sessionDetails2 = (SessionDetails) cVarA.f(dVar, 0, SessionDetails$$serializer.INSTANCE, sessionDetails2);
                    i11 |= 1;
                } else if (iD == 1) {
                    time3 = (Time) cVarA.j(dVar, 1, Time$$serializer.INSTANCE, time3);
                    i11 |= 2;
                } else {
                    if (iD != 2) {
                        throw new UnknownFieldException(iD);
                    }
                    map2 = (Map) cVarA.j(dVar, 2, (d9.a) fVarArr[2].getValue(), map2);
                    i11 |= 4;
                }
            }
            i10 = i11;
            sessionDetails = sessionDetails2;
            time = time3;
            map = map2;
        }
        cVarA.b(dVar);
        return new SessionData(i10, sessionDetails, time, map, (y) null);
    }

    @Override // d9.b, d9.c, d9.a
    public final f9.d getDescriptor() {
        return descriptor;
    }

    @Override // d9.c
    public final void serialize(g9.f encoder, SessionData value) {
        kotlin.jvm.internal.k.f(encoder, "encoder");
        kotlin.jvm.internal.k.f(value, "value");
        f9.d dVar = descriptor;
        g9.d dVarA = encoder.a(dVar);
        SessionData.write$Self$com_google_firebase_firebase_sessions(value, dVarA, dVar);
        dVarA.b(dVar);
    }

    @Override // h9.f
    public d9.b[] typeParametersSerializers() {
        return h9.f.a.a(this);
    }
}
