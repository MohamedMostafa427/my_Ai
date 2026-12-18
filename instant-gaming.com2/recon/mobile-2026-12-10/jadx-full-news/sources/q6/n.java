package q6;

import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d7.a f16933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w6.k f16934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w6.j f16935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w6.c f16936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final w6.b f16937e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16938a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f16938a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16938a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16938a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16938a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        d7.a aVarE = w6.s.e("type.googleapis.com/google.crypto.tink.AesEaxKey");
        f16933a = aVarE;
        f16934b = w6.k.a(new j(), i.class, w6.p.class);
        f16935c = w6.j.a(new k(), aVarE, w6.p.class);
        f16936d = w6.c.a(new l(), g.class, w6.o.class);
        f16937e = w6.b.a(new w6.b.InterfaceC0264b() { // from class: q6.m
            @Override // w6.b.InterfaceC0264b
            public final p6.f a(w6.q qVar, p6.p pVar) {
                return n.b((w6.o) qVar, pVar);
            }
        }, aVarE, w6.o.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g b(w6.o oVar, p6.p pVar) throws GeneralSecurityException {
        if (!oVar.f().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesEaxParameters.parseParameters");
        }
        try {
            b7.i iVarY = b7.i.Y(oVar.g(), com.google.crypto.tink.shaded.protobuf.n.b());
            if (iVarY.W() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return g.a().e(i.a().c(iVarY.U().size()).b(iVarY.V().T()).d(16).e(e(oVar.e())).a()).d(d7.b.a(iVarY.U().w(), p6.p.b(pVar))).c(oVar.c()).a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesEaxcKey failed");
        }
    }

    public static void c() {
        d(w6.i.a());
    }

    public static void d(w6.i iVar) {
        iVar.h(f16934b);
        iVar.g(f16935c);
        iVar.f(f16936d);
        iVar.e(f16937e);
    }

    private static i.c e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f16938a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return i.c.f16918b;
        }
        if (i10 == 2 || i10 == 3) {
            return i.c.f16919c;
        }
        if (i10 == 4) {
            return i.c.f16920d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
