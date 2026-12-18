package com.google.firebase.sessions.settings;

import d9.b;
import e9.a;
import f9.d;
import g9.c;
import g9.e;
import h9.f;
import h9.g;
import h9.j;
import h9.t;
import kotlin.jvm.internal.k;
import kotlinx.serialization.UnknownFieldException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class SessionConfigs$$serializer implements f {
    public static final SessionConfigs$$serializer INSTANCE;
    private static final d descriptor;

    static {
        SessionConfigs$$serializer sessionConfigs$$serializer = new SessionConfigs$$serializer();
        INSTANCE = sessionConfigs$$serializer;
        t tVar = new t("com.google.firebase.sessions.settings.SessionConfigs", sessionConfigs$$serializer, 5);
        tVar.p("sessionsEnabled", false);
        tVar.p("sessionSamplingRate", false);
        tVar.p("sessionTimeoutSeconds", false);
        tVar.p("cacheDurationSeconds", false);
        tVar.p("cacheUpdatedTimeSeconds", false);
        descriptor = tVar;
    }

    private SessionConfigs$$serializer() {
    }

    @Override // h9.f
    public final b[] childSerializers() {
        b bVarA = a.a(h9.b.f13579a);
        b bVarA2 = a.a(h9.d.f13581a);
        g gVar = g.f13589a;
        return new b[]{bVarA, bVarA2, a.a(gVar), a.a(gVar), a.a(j.f13592a)};
    }

    @Override // d9.a
    public final SessionConfigs deserialize(e decoder) {
        int i10;
        Boolean bool;
        Double d10;
        Integer num;
        Integer num2;
        Long l10;
        k.f(decoder, "decoder");
        d dVar = descriptor;
        c cVarA = decoder.a(dVar);
        Boolean bool2 = null;
        if (cVarA.o()) {
            Boolean bool3 = (Boolean) cVarA.j(dVar, 0, h9.b.f13579a, null);
            Double d11 = (Double) cVarA.j(dVar, 1, h9.d.f13581a, null);
            g gVar = g.f13589a;
            Integer num3 = (Integer) cVarA.j(dVar, 2, gVar, null);
            bool = bool3;
            num2 = (Integer) cVarA.j(dVar, 3, gVar, null);
            l10 = (Long) cVarA.j(dVar, 4, j.f13592a, null);
            num = num3;
            d10 = d11;
            i10 = 31;
        } else {
            boolean z10 = true;
            int i11 = 0;
            Double d12 = null;
            Integer num4 = null;
            Integer num5 = null;
            Long l11 = null;
            while (z10) {
                int iD = cVarA.d(dVar);
                if (iD == -1) {
                    z10 = false;
                } else if (iD == 0) {
                    bool2 = (Boolean) cVarA.j(dVar, 0, h9.b.f13579a, bool2);
                    i11 |= 1;
                } else if (iD == 1) {
                    d12 = (Double) cVarA.j(dVar, 1, h9.d.f13581a, d12);
                    i11 |= 2;
                } else if (iD == 2) {
                    num4 = (Integer) cVarA.j(dVar, 2, g.f13589a, num4);
                    i11 |= 4;
                } else if (iD == 3) {
                    num5 = (Integer) cVarA.j(dVar, 3, g.f13589a, num5);
                    i11 |= 8;
                } else {
                    if (iD != 4) {
                        throw new UnknownFieldException(iD);
                    }
                    l11 = (Long) cVarA.j(dVar, 4, j.f13592a, l11);
                    i11 |= 16;
                }
            }
            i10 = i11;
            bool = bool2;
            d10 = d12;
            num = num4;
            num2 = num5;
            l10 = l11;
        }
        cVarA.b(dVar);
        return new SessionConfigs(i10, bool, d10, num, num2, l10, null);
    }

    @Override // d9.b, d9.c, d9.a
    public final d getDescriptor() {
        return descriptor;
    }

    @Override // d9.c
    public final void serialize(g9.f encoder, SessionConfigs value) {
        k.f(encoder, "encoder");
        k.f(value, "value");
        d dVar = descriptor;
        g9.d dVarA = encoder.a(dVar);
        SessionConfigs.write$Self$com_google_firebase_firebase_sessions(value, dVarA, dVar);
        dVarA.b(dVar);
    }

    @Override // h9.f
    public b[] typeParametersSerializers() {
        return f.a.a(this);
    }
}
