package x6;

import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import w6.s;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d7.a f18490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w6.k f18491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w6.j f18492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w6.c f18493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final w6.b f18494e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18495a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f18495a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18495a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18495a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18495a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        d7.a aVarE = s.e("type.googleapis.com/google.crypto.tink.AesCmacKey");
        f18490a = aVarE;
        f18491b = w6.k.a(new q6.j(), d.class, w6.p.class);
        f18492c = w6.j.a(new q6.k(), aVarE, w6.p.class);
        f18493d = w6.c.a(new q6.l(), x6.a.class, w6.o.class);
        f18494e = w6.b.a(new w6.b.InterfaceC0265b() { // from class: x6.e
            @Override // w6.b.InterfaceC0265b
            public final p6.f a(w6.q qVar, p6.p pVar) {
                return f.b((w6.o) qVar, pVar);
            }
        }, aVarE, w6.o.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static x6.a b(w6.o oVar, p6.p pVar) throws GeneralSecurityException {
        if (!oVar.f().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacParameters.parseParameters");
        }
        try {
            b7.a aVarY = b7.a.Y(oVar.g(), com.google.crypto.tink.shaded.protobuf.n.b());
            if (aVarY.W() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return x6.a.c().e(d.a().b(aVarY.U().size()).c(aVarY.V().T()).d(e(oVar.e())).a()).c(d7.b.a(aVarY.U().w(), p6.p.b(pVar))).d(oVar.c()).a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing AesCmacKey failed");
        }
    }

    public static void c() {
        d(w6.i.a());
    }

    public static void d(w6.i iVar) {
        iVar.h(f18491b);
        iVar.g(f18492c);
        iVar.f(f18493d);
        iVar.e(f18494e);
    }

    private static d.c e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f18495a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return d.c.f18485b;
        }
        if (i10 == 2) {
            return d.c.f18486c;
        }
        if (i10 == 3) {
            return d.c.f18487d;
        }
        if (i10 == 4) {
            return d.c.f18488e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
