package com.google.firebase.sessions;

import h9.t;
import h9.z;
import kotlinx.serialization.UnknownFieldException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public /* synthetic */ class ProcessData$$serializer implements h9.f {
    public static final ProcessData$$serializer INSTANCE;
    private static final f9.d descriptor;

    static {
        ProcessData$$serializer processData$$serializer = new ProcessData$$serializer();
        INSTANCE = processData$$serializer;
        t tVar = new t("com.google.firebase.sessions.ProcessData", processData$$serializer, 2);
        tVar.p("pid", false);
        tVar.p("uuid", false);
        descriptor = tVar;
    }

    private ProcessData$$serializer() {
    }

    @Override // h9.f
    public final d9.b[] childSerializers() {
        return new d9.b[]{h9.g.f13606a, z.f13642a};
    }

    @Override // d9.a
    public final ProcessData deserialize(g9.e decoder) {
        int iN;
        String strE;
        int i10;
        kotlin.jvm.internal.j.f(decoder, "decoder");
        f9.d dVar = descriptor;
        g9.c cVarA = decoder.a(dVar);
        if (cVarA.o()) {
            iN = cVarA.n(dVar, 0);
            strE = cVarA.e(dVar, 1);
            i10 = 3;
        } else {
            boolean z10 = true;
            iN = 0;
            int i11 = 0;
            String strE2 = null;
            while (z10) {
                int iD = cVarA.d(dVar);
                if (iD == -1) {
                    z10 = false;
                } else if (iD == 0) {
                    iN = cVarA.n(dVar, 0);
                    i11 |= 1;
                } else {
                    if (iD != 1) {
                        throw new UnknownFieldException(iD);
                    }
                    strE2 = cVarA.e(dVar, 1);
                    i11 |= 2;
                }
            }
            strE = strE2;
            i10 = i11;
        }
        cVarA.b(dVar);
        return new ProcessData(i10, iN, strE, null);
    }

    @Override // d9.b, d9.c, d9.a
    public final f9.d getDescriptor() {
        return descriptor;
    }

    @Override // d9.c
    public final void serialize(g9.f encoder, ProcessData value) {
        kotlin.jvm.internal.j.f(encoder, "encoder");
        kotlin.jvm.internal.j.f(value, "value");
        f9.d dVar = descriptor;
        g9.d dVarA = encoder.a(dVar);
        ProcessData.write$Self$com_google_firebase_firebase_sessions(value, dVarA, dVar);
        dVarA.b(dVar);
    }

    @Override // h9.f
    public d9.b[] typeParametersSerializers() {
        return h9.f.a.a(this);
    }
}
