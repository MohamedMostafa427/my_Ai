package q6;

import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d7.a f16959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w6.k f16960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w6.j f16961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w6.c f16962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final w6.b f16963e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16964a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f16964a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16964a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16964a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16964a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        d7.a aVarE = w6.s.e("type.googleapis.com/google.crypto.tink.AesGcmKey");
        f16959a = aVarE;
        f16960b = w6.k.a(new j(), q.class, w6.p.class);
        f16961c = w6.j.a(new k(), aVarE, w6.p.class);
        f16962d = w6.c.a(new l(), o.class, w6.o.class);
        f16963e = w6.b.a(new w6.b.InterfaceC0264b() { // from class: q6.r
            @Override // w6.b.InterfaceC0264b
            public final p6.f a(w6.q qVar, p6.p pVar) {
                return s.b((w6.o) qVar, pVar);
            }
        }, aVarE, w6.o.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static o b(w6.o oVar, p6.p pVar) throws GeneralSecurityException {
        if (!oVar.f().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesGcmParameters.parseParameters");
        }
        try {
            b7.l lVarW = b7.l.W(oVar.g(), com.google.crypto.tink.shaded.protobuf.n.b());
            if (lVarW.U() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return o.a().e(q.a().c(lVarW.T().size()).b(12).d(16).e(e(oVar.e())).a()).d(d7.b.a(lVarW.T().w(), p6.p.b(pVar))).c(oVar.c()).a();
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing AesGcmKey failed");
        }
    }

    public static void c() {
        d(w6.i.a());
    }

    public static void d(w6.i iVar) {
        iVar.h(f16960b);
        iVar.g(f16961c);
        iVar.f(f16962d);
        iVar.e(f16963e);
    }

    private static q.c e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f16964a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return q.c.f16955b;
        }
        if (i10 == 2 || i10 == 3) {
            return q.c.f16956c;
        }
        if (i10 == 4) {
            return q.c.f16957d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
