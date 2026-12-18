package x6;

import b7.u;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.security.GeneralSecurityException;
import w6.s;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d7.a f18511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w6.k f18512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final w6.j f18513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w6.c f18514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final w6.b f18515e;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f18517b;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f18517b = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18517b[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18517b[OutputPrefixType.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18517b[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[HashType.values().length];
            f18516a = iArr2;
            try {
                iArr2[HashType.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18516a[HashType.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18516a[HashType.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18516a[HashType.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18516a[HashType.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        d7.a aVarE = s.e("type.googleapis.com/google.crypto.tink.HmacKey");
        f18511a = aVarE;
        f18512b = w6.k.a(new q6.j(), l.class, w6.p.class);
        f18513c = w6.j.a(new q6.k(), aVarE, w6.p.class);
        f18514d = w6.c.a(new q6.l(), i.class, w6.o.class);
        f18515e = w6.b.a(new w6.b.InterfaceC0264b() { // from class: x6.m
            @Override // w6.b.InterfaceC0264b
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
        iVar.h(f18512b);
        iVar.g(f18513c);
        iVar.f(f18514d);
        iVar.e(f18515e);
    }

    private static l.c e(HashType hashType) throws GeneralSecurityException {
        int i10 = a.f18516a[hashType.ordinal()];
        if (i10 == 1) {
            return l.c.f18500b;
        }
        if (i10 == 2) {
            return l.c.f18501c;
        }
        if (i10 == 3) {
            return l.c.f18502d;
        }
        if (i10 == 4) {
            return l.c.f18503e;
        }
        if (i10 == 5) {
            return l.c.f18504f;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + hashType.getNumber());
    }

    private static l.d f(OutputPrefixType outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f18517b[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return l.d.f18506b;
        }
        if (i10 == 2) {
            return l.d.f18507c;
        }
        if (i10 == 3) {
            return l.d.f18508d;
        }
        if (i10 == 4) {
            return l.d.f18509e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + outputPrefixType.getNumber());
    }
}
