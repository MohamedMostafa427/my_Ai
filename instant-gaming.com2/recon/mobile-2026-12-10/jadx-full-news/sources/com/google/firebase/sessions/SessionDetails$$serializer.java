package com.google.firebase.sessions;

import h9.t;
import h9.z;
import kotlinx.serialization.UnknownFieldException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class SessionDetails$$serializer implements h9.f {
    public static final SessionDetails$$serializer INSTANCE;
    private static final f9.d descriptor;

    static {
        SessionDetails$$serializer sessionDetails$$serializer = new SessionDetails$$serializer();
        INSTANCE = sessionDetails$$serializer;
        t tVar = new t("com.google.firebase.sessions.SessionDetails", sessionDetails$$serializer, 4);
        tVar.p("sessionId", false);
        tVar.p("firstSessionId", false);
        tVar.p("sessionIndex", false);
        tVar.p("sessionStartTimestampUs", false);
        descriptor = tVar;
    }

    private SessionDetails$$serializer() {
    }

    @Override // h9.f
    public final d9.b[] childSerializers() {
        z zVar = z.f13625a;
        return new d9.b[]{zVar, zVar, h9.g.f13589a, h9.j.f13592a};
    }

    @Override // d9.a
    public final SessionDetails deserialize(g9.e decoder) {
        String strE;
        int i10;
        int iN;
        String str;
        long jP;
        kotlin.jvm.internal.k.f(decoder, "decoder");
        f9.d dVar = descriptor;
        g9.c cVarA = decoder.a(dVar);
        if (cVarA.o()) {
            strE = cVarA.e(dVar, 0);
            String strE2 = cVarA.e(dVar, 1);
            i10 = 15;
            iN = cVarA.n(dVar, 2);
            str = strE2;
            jP = cVarA.p(dVar, 3);
        } else {
            strE = null;
            String strE3 = null;
            boolean z10 = true;
            long jP2 = 0;
            int i11 = 0;
            int iN2 = 0;
            while (z10) {
                int iD = cVarA.d(dVar);
                if (iD == -1) {
                    z10 = false;
                } else if (iD == 0) {
                    strE = cVarA.e(dVar, 0);
                    i11 |= 1;
                } else if (iD == 1) {
                    strE3 = cVarA.e(dVar, 1);
                    i11 |= 2;
                } else if (iD == 2) {
                    iN2 = cVarA.n(dVar, 2);
                    i11 |= 4;
                } else {
                    if (iD != 3) {
                        throw new UnknownFieldException(iD);
                    }
                    jP2 = cVarA.p(dVar, 3);
                    i11 |= 8;
                }
            }
            i10 = i11;
            iN = iN2;
            str = strE3;
            jP = jP2;
        }
        String str2 = strE;
        cVarA.b(dVar);
        return new SessionDetails(i10, str2, str, iN, jP, null);
    }

    @Override // d9.b, d9.c, d9.a
    public final f9.d getDescriptor() {
        return descriptor;
    }

    @Override // d9.c
    public final void serialize(g9.f encoder, SessionDetails value) {
        kotlin.jvm.internal.k.f(encoder, "encoder");
        kotlin.jvm.internal.k.f(value, "value");
        f9.d dVar = descriptor;
        g9.d dVarA = encoder.a(dVar);
        SessionDetails.write$Self$com_google_firebase_firebase_sessions(value, dVarA, dVar);
        dVarA.b(dVar);
    }

    @Override // h9.f
    public d9.b[] typeParametersSerializers() {
        return h9.f.a.a(this);
    }
}
