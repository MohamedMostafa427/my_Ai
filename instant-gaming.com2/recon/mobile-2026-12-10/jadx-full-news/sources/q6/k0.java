package q6;

import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d7.a f16927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w6.k f16928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w6.j f16929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w6.c f16930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final w6.b f16931e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16932a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f16932a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16932a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16932a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16932a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        d7.a aVarE = w6.s.e("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        f16927a = aVarE;
        f16928b = w6.k.a(new j(), i0.class, w6.p.class);
        f16929c = w6.j.a(new k(), aVarE, w6.p.class);
        f16930d = w6.c.a(new l(), g0.class, w6.o.class);
        f16931e = w6.b.a(new w6.b.InterfaceC0264b() { // from class: q6.j0
            @Override // w6.b.InterfaceC0264b
            public final p6.f a(w6.q qVar, p6.p pVar) {
                return k0.b((w6.o) qVar, pVar);
            }
        }, aVarE, w6.o.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 b(w6.o oVar, p6.p pVar) throws GeneralSecurityException {
        if (!oVar.f().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305Parameters.parseParameters");
        }
        try {
            b7.f0 f0VarW = b7.f0.W(oVar.g(), com.google.crypto.tink.shaded.protobuf.n.b());
            if (f0VarW.U() == 0) {
                return g0.a(e(oVar.e()), d7.b.a(f0VarW.T().w(), p6.p.b(pVar)), oVar.c());
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (InvalidProtocolBufferException unused) {
            throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
        }
    }

    public static void c() {
        d(w6.i.a());
    }

    public static void d(w6.i iVar) {
        iVar.h(f16928b);
        iVar.g(f16929c);
        iVar.f(f16930d);
        iVar.e(f16931e);
    }

    private static i0.a e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f16932a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return i0.a.f16923b;
        }
        if (i10 == 2 || i10 == 3) {
            return i0.a.f16924c;
        }
        if (i10 == 4) {
            return i0.a.f16925d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
