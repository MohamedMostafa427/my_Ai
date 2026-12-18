package x6;

import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import w6.s;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d7.a f18474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w6.k f18475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w6.j f18476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w6.c f18477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final w6.b f18478e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18479a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f18479a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18479a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18479a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18479a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        d7.a aVarE = s.e("type.googleapis.com/google.crypto.tink.AesCmacKey");
        f18474a = aVarE;
        f18475b = w6.k.a(new q6.j(), d.class, w6.p.class);
        f18476c = w6.j.a(new q6.k(), aVarE, w6.p.class);
        f18477d = w6.c.a(new q6.l(), x6.a.class, w6.o.class);
        f18478e = w6.b.a(new w6.b.InterfaceC0264b() { // from class: x6.e
            @Override // w6.b.InterfaceC0264b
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
        iVar.h(f18475b);
        iVar.g(f18476c);
        iVar.f(f18477d);
        iVar.e(f18478e);
    }

    private static d.c e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f18479a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return d.c.f18469b;
        }
        if (i10 == 2) {
            return d.c.f18470c;
        }
        if (i10 == 3) {
            return d.c.f18471d;
        }
        if (i10 == 4) {
            return d.c.f18472e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
