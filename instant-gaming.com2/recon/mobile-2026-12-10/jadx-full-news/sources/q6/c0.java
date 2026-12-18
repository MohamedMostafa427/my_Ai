package q6;

import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d7.a f16879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w6.k f16880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w6.j f16881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w6.c f16882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final w6.b f16883e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16884a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f16884a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16884a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16884a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16884a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        d7.a aVarE = w6.s.e("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        f16879a = aVarE;
        f16880b = w6.k.a(new j(), a0.class, w6.p.class);
        f16881c = w6.j.a(new k(), aVarE, w6.p.class);
        f16882d = w6.c.a(new l(), y.class, w6.o.class);
        f16883e = w6.b.a(new w6.b.InterfaceC0264b() { // from class: q6.b0
            @Override // w6.b.InterfaceC0264b
            public final p6.f a(w6.q qVar, p6.p pVar) {
                return c0.b((w6.o) qVar, pVar);
            }
        }, aVarE, w6.o.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static y b(w6.o oVar, p6.p pVar) throws GeneralSecurityException {
        if (!oVar.f().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305Parameters.parseParameters");
        }
        try {
            b7.r rVarW = b7.r.W(oVar.g(), com.google.crypto.tink.shaded.protobuf.n.b());
            if (rVarW.U() == 0) {
                return y.a(e(oVar.e()), d7.b.a(rVarW.T().w(), p6.p.b(pVar)), oVar.c());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
        }
    }

    public static void c() {
        d(w6.i.a());
    }

    public static void d(w6.i iVar) {
        iVar.h(f16880b);
        iVar.g(f16881c);
        iVar.f(f16882d);
        iVar.e(f16883e);
    }

    private static a0.a e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f16884a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return a0.a.f16875b;
        }
        if (i10 == 2 || i10 == 3) {
            return a0.a.f16876c;
        }
        if (i10 == 4) {
            return a0.a.f16877d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
