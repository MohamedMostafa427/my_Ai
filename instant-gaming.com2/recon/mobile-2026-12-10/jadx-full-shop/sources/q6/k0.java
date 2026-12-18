package q6;

import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d7.a f16943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w6.k f16944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w6.j f16945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w6.c f16946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final w6.b f16947e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16948a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f16948a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16948a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16948a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16948a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        d7.a aVarE = w6.s.e("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        f16943a = aVarE;
        f16944b = w6.k.a(new j(), i0.class, w6.p.class);
        f16945c = w6.j.a(new k(), aVarE, w6.p.class);
        f16946d = w6.c.a(new l(), g0.class, w6.o.class);
        f16947e = w6.b.a(new w6.b.InterfaceC0265b() { // from class: q6.j0
            @Override // w6.b.InterfaceC0265b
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
        iVar.h(f16944b);
        iVar.g(f16945c);
        iVar.f(f16946d);
        iVar.e(f16947e);
    }

    private static i0.a e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f16948a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return i0.a.f16939b;
        }
        if (i10 == 2 || i10 == 3) {
            return i0.a.f16940c;
        }
        if (i10 == 4) {
            return i0.a.f16941d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
