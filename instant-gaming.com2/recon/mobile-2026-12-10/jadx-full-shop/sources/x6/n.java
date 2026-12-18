package x6;

import b7.u;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import w6.s;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d7.a f18527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w6.k f18528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w6.j f18529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w6.c f18530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final w6.b f18531e;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f18533b;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f18533b = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18533b[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18533b[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18533b[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[HashType.values().length];
            f18532a = iArr2;
            try {
                iArr2[HashType.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18532a[HashType.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18532a[HashType.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18532a[HashType.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18532a[HashType.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        d7.a aVarE = s.e("type.googleapis.com/google.crypto.tink.HmacKey");
        f18527a = aVarE;
        f18528b = w6.k.a(new q6.j(), l.class, w6.p.class);
        f18529c = w6.j.a(new q6.k(), aVarE, w6.p.class);
        f18530d = w6.c.a(new q6.l(), i.class, w6.o.class);
        f18531e = w6.b.a(new w6.b.InterfaceC0265b() { // from class: x6.m
            @Override // w6.b.InterfaceC0265b
            public final p6.f a(w6.q qVar, p6.p pVar) {
                return n.b((w6.o) qVar, pVar);
            }
        }, aVarE, w6.o.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static i b(w6.o oVar, p6.p pVar) throws GeneralSecurityException {
        if (!oVar.f().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
        }
        try {
            u uVarZ = u.Z(oVar.g(), com.google.crypto.tink.shaded.protobuf.n.b());
            if (uVarZ.X() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return i.c().e(l.a().c(uVarZ.V().size()).d(uVarZ.W().V()).b(e(uVarZ.W().U())).e(f(oVar.e())).a()).d(d7.b.a(uVarZ.V().w(), p6.p.b(pVar))).c(oVar.c()).a();
        } catch (InvalidProtocolBufferException | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing HmacKey failed");
        }
    }

    public static void c() {
        d(w6.i.a());
    }

    public static void d(w6.i iVar) {
        iVar.h(f18528b);
        iVar.g(f18529c);
        iVar.f(f18530d);
        iVar.e(f18531e);
    }

    private static l.c e(HashType hashType) throws GeneralSecurityException {
        int i10 = a.f18532a[hashType.ordinal()];
        if (i10 == 1) {
            return l.c.f18516b;
        }
        if (i10 == 2) {
            return l.c.f18517c;
        }
        if (i10 == 3) {
            return l.c.f18518d;
        }
        if (i10 == 4) {
            return l.c.f18519e;
        }
        if (i10 == 5) {
            return l.c.f18520f;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    private static l.d f(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f18533b[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return l.d.f18522b;
        }
        if (i10 == 2) {
            return l.d.f18523c;
        }
        if (i10 == 3) {
            return l.d.f18524d;
        }
        if (i10 == 4) {
            return l.d.f18525e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
