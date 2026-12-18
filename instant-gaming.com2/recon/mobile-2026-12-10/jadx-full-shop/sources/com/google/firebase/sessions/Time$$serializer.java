package com.google.firebase.sessions;

import h9.t;
import kotlinx.serialization.UnknownFieldException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class Time$$serializer implements h9.f {
    public static final Time$$serializer INSTANCE;
    private static final f9.d descriptor;

    static {
        Time$$serializer time$$serializer = new Time$$serializer();
        INSTANCE = time$$serializer;
        t tVar = new t("com.google.firebase.sessions.Time", time$$serializer, 3);
        tVar.p("ms", false);
        tVar.p("us", true);
        tVar.p("seconds", true);
        descriptor = tVar;
    }

    private Time$$serializer() {
    }

    @Override // h9.f
    public final d9.b[] childSerializers() {
        h9.j jVar = h9.j.f13609a;
        return new d9.b[]{jVar, jVar, jVar};
    }

    @Override // d9.a
    public final Time deserialize(g9.e decoder) {
        int i10;
        long jP;
        long j10;
        long j11;
        kotlin.jvm.internal.j.f(decoder, "decoder");
        f9.d dVar = descriptor;
        g9.c cVarA = decoder.a(dVar);
        if (cVarA.o()) {
            long jP2 = cVarA.p(dVar, 0);
            long jP3 = cVarA.p(dVar, 1);
            jP = cVarA.p(dVar, 2);
            i10 = 7;
            j10 = jP2;
            j11 = jP3;
        } else {
            long jP4 = 0;
            boolean z10 = true;
            int i11 = 0;
            long jP5 = 0;
            long jP6 = 0;
            while (z10) {
                int iD = cVarA.d(dVar);
                if (iD == -1) {
                    z10 = false;
                } else if (iD == 0) {
                    jP5 = cVarA.p(dVar, 0);
                    i11 |= 1;
                } else if (iD == 1) {
                    jP6 = cVarA.p(dVar, 1);
                    i11 |= 2;
                } else {
                    if (iD != 2) {
                        throw new UnknownFieldException(iD);
                    }
                    jP4 = cVarA.p(dVar, 2);
                    i11 |= 4;
                }
            }
            i10 = i11;
            jP = jP4;
            j10 = jP5;
            j11 = jP6;
        }
        cVarA.b(dVar);
        return new Time(i10, j10, j11, jP, null);
    }

    @Override // d9.b, d9.c, d9.a
    public final f9.d getDescriptor() {
        return descriptor;
    }

    @Override // d9.c
    public final void serialize(g9.f encoder, Time value) {
        kotlin.jvm.internal.j.f(encoder, "encoder");
        kotlin.jvm.internal.j.f(value, "value");
        f9.d dVar = descriptor;
        g9.d dVarA = encoder.a(dVar);
        Time.write$Self$com_google_firebase_firebase_sessions(value, dVarA, dVar);
        dVarA.b(dVar);
    }

    @Override // h9.f
    public d9.b[] typeParametersSerializers() {
        return h9.f.a.a(this);
    }
}
