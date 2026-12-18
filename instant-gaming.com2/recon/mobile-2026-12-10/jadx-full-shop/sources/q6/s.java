package q6;

import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d7.a f16975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w6.k f16976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w6.j f16977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w6.c f16978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final w6.b f16979e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16980a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f16980a = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16980a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16980a[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16980a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        d7.a aVarE = w6.s.e("type.googleapis.com/google.crypto.tink.AesGcmKey");
        f16975a = aVarE;
        f16976b = w6.k.a(new j(), q.class, w6.p.class);
        f16977c = w6.j.a(new k(), aVarE, w6.p.class);
        f16978d = w6.c.a(new l(), o.class, w6.o.class);
        f16979e = w6.b.a(new w6.b.InterfaceC0265b() { // from class: q6.r
            @Override // w6.b.InterfaceC0265b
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
        iVar.h(f16976b);
        iVar.g(f16977c);
        iVar.f(f16978d);
        iVar.e(f16979e);
    }

    private static q.c e(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f16980a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return q.c.f16971b;
        }
        if (i10 == 2 || i10 == 3) {
            return q.c.f16972c;
        }
        if (i10 == 4) {
            return q.c.f16973d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
