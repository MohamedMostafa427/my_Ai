package q6;

import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d7.a f16981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w6.k f16982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w6.j f16983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w6.c f16984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final w6.b f16985e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16986a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f16986a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16986a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16986a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16986a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        d7.a aVarE = w6.s.e("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        f16981a = aVarE;
        f16982b = w6.k.a(new j(), v.class, w6.p.class);
        f16983c = w6.j.a(new k(), aVarE, w6.p.class);
        f16984d = w6.c.a(new l(), t.class, w6.o.class);
        f16985e = w6.b.a(new w6.b.InterfaceC0264b() { // from class: q6.w
            @Override // w6.b.InterfaceC0264b
            public final p6.f a(w6.q qVar, p6.p pVar) {
                return x.b((w6.o) qVar, pVar);
            }
        }, aVarE, w6.o.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static t b(w6.o oVar, p6.p pVar) throws GeneralSecurityException {
        if (!oVar.f().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivParameters.parseParameters");
        }
        try {
            b7.n nVarW = b7.n.W(oVar.g(), com.google.crypto.tink.shaded.protobuf.n.b());
            if (nVarW.U() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return t.a().e(v.a().b(nVarW.T().size()).c(e(oVar.e())).a()).d(d7.b.a(nVarW.T().w(), p6.p.b(pVar))).c(oVar.c()).a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
        }
    }

    public static void c() {
        d(w6.i.a());
    }

    public static void d(w6.i iVar) {
        iVar.h(f16982b);
        iVar.g(f16983c);
        iVar.f(f16984d);
        iVar.e(f16985e);
    }

    private static v.c e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f16986a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return v.c.f16977b;
        }
        if (i10 == 2 || i10 == 3) {
            return v.c.f16978c;
        }
        if (i10 == 4) {
            return v.c.f16979d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
