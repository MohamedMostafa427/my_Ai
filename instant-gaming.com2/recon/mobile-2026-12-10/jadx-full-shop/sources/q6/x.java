package q6;

import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d7.a f16997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w6.k f16998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w6.j f16999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w6.c f17000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final w6.b f17001e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17002a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f17002a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17002a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17002a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17002a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        d7.a aVarE = w6.s.e("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        f16997a = aVarE;
        f16998b = w6.k.a(new j(), v.class, w6.p.class);
        f16999c = w6.j.a(new k(), aVarE, w6.p.class);
        f17000d = w6.c.a(new l(), t.class, w6.o.class);
        f17001e = w6.b.a(new w6.b.InterfaceC0265b() { // from class: q6.w
            @Override // w6.b.InterfaceC0265b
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
        iVar.h(f16998b);
        iVar.g(f16999c);
        iVar.f(f17000d);
        iVar.e(f17001e);
    }

    private static v.c e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f17002a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return v.c.f16993b;
        }
        if (i10 == 2 || i10 == 3) {
            return v.c.f16994c;
        }
        if (i10 == 4) {
            return v.c.f16995d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
