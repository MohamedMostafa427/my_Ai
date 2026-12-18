package x6;

import com.google.crypto.tink.proto.OutputPrefixType;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
class r implements p6.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f18522a = Logger.getLogger(r.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f18523b = {0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r f18524c = new r();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b implements p6.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.crypto.tink.g f18525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final z6.b.a f18526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final z6.b.a f18527c;

        @Override // p6.m
        public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length <= 5) {
                this.f18527c.a();
                throw new GeneralSecurityException("tag too short");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            for (com.google.crypto.tink.g.c cVar : this.f18525a.f(bArrCopyOf)) {
                byte[] bArrA = cVar.f().equals(OutputPrefixType.LEGACY) ? c7.f.a(bArr2, r.f18523b) : bArr2;
                try {
                    ((p6.m) cVar.g()).a(bArrCopyOfRange, bArrA);
                    this.f18527c.b(cVar.d(), bArrA.length);
                    return;
                } catch (GeneralSecurityException e10) {
                    r.f18522a.info("tag prefix matches a key, but cannot verify: " + e10);
                }
            }
            for (com.google.crypto.tink.g.c cVar2 : this.f18525a.h()) {
                try {
                    ((p6.m) cVar2.g()).a(bArr, bArr2);
                    this.f18527c.b(cVar2.d(), bArr2.length);
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f18527c.a();
            throw new GeneralSecurityException("invalid MAC");
        }

        @Override // p6.m
        public byte[] b(byte[] bArr) throws GeneralSecurityException {
            if (this.f18525a.e().f().equals(OutputPrefixType.LEGACY)) {
                bArr = c7.f.a(bArr, r.f18523b);
            }
            try {
                byte[] bArrA = c7.f.a(this.f18525a.e().b(), ((p6.m) this.f18525a.e().g()).b(bArr));
                this.f18526b.b(this.f18525a.e().d(), bArr.length);
                return bArrA;
            } catch (GeneralSecurityException e10) {
                this.f18526b.a();
                throw e10;
            }
        }

        private b(com.google.crypto.tink.g gVar) {
            this.f18525a = gVar;
            if (!gVar.i()) {
                z6.b.a aVar = w6.f.f17945a;
                this.f18526b = aVar;
                this.f18527c = aVar;
            } else {
                z6.b bVarA = w6.g.b().a();
                z6.c cVarA = w6.f.a(gVar);
                this.f18526b = bVarA.a(cVarA, "mac", "compute");
                this.f18527c = bVarA.a(cVarA, "mac", "verify");
            }
        }
    }

    r() {
    }

    public static void f() {
        com.google.crypto.tink.h.n(f18524c);
    }

    private void g(com.google.crypto.tink.g gVar) throws GeneralSecurityException {
        Iterator it = gVar.c().iterator();
        while (it.hasNext()) {
            for (com.google.crypto.tink.g.c cVar : (List) it.next()) {
                if (cVar.c() instanceof p) {
                    p pVar = (p) cVar.c();
                    d7.a aVarA = d7.a.a(cVar.b());
                    if (!aVarA.equals(pVar.a())) {
                        throw new GeneralSecurityException("Mac Key with parameters " + pVar.b() + " has wrong output prefix (" + pVar.a() + ") instead of (" + aVarA + ")");
                    }
                }
            }
        }
    }

    @Override // p6.o
    public Class a() {
        return p6.m.class;
    }

    @Override // p6.o
    public Class b() {
        return p6.m.class;
    }

    @Override // p6.o
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public p6.m c(com.google.crypto.tink.g gVar) throws GeneralSecurityException {
        g(gVar);
        return new b(gVar);
    }
}
