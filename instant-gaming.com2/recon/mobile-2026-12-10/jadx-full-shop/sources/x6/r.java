package x6;

import com.google.crypto.tink.proto.OutputPrefixType;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
class r implements p6.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f18538a = Logger.getLogger(r.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f18539b = {0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r f18540c = new r();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b implements p6.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.crypto.tink.g f18541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final z6.b.a f18542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final z6.b.a f18543c;

        @Override // p6.m
        public void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length <= 5) {
                this.f18543c.a();
                throw new GeneralSecurityException("tag too short");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            for (com.google.crypto.tink.g.c cVar : this.f18541a.f(bArrCopyOf)) {
                byte[] bArrA = cVar.f().equals(OutputPrefixType.LEGACY) ? c7.f.a(bArr2, r.f18539b) : bArr2;
                try {
                    ((p6.m) cVar.g()).a(bArrCopyOfRange, bArrA);
                    this.f18543c.b(cVar.d(), bArrA.length);
                    return;
                } catch (GeneralSecurityException e10) {
                    r.f18538a.info("tag prefix matches a key, but cannot verify: " + e10);
                }
            }
            for (com.google.crypto.tink.g.c cVar2 : this.f18541a.h()) {
                try {
                    ((p6.m) cVar2.g()).a(bArr, bArr2);
                    this.f18543c.b(cVar2.d(), bArr2.length);
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f18543c.a();
            throw new GeneralSecurityException("invalid MAC");
        }

        @Override // p6.m
        public byte[] b(byte[] bArr) throws GeneralSecurityException {
            if (this.f18541a.e().f().equals(OutputPrefixType.LEGACY)) {
                bArr = c7.f.a(bArr, r.f18539b);
            }
            try {
                byte[] bArrA = c7.f.a(this.f18541a.e().b(), ((p6.m) this.f18541a.e().g()).b(bArr));
                this.f18542b.b(this.f18541a.e().d(), bArr.length);
                return bArrA;
            } catch (GeneralSecurityException e10) {
                this.f18542b.a();
                throw e10;
            }
        }

        private b(com.google.crypto.tink.g gVar) {
            this.f18541a = gVar;
            if (!gVar.i()) {
                z6.b.a aVar = w6.f.f17960a;
                this.f18542b = aVar;
                this.f18543c = aVar;
            } else {
                z6.b bVarA = w6.g.b().a();
                z6.c cVarA = w6.f.a(gVar);
                this.f18542b = bVarA.a(cVarA, "mac", "compute");
                this.f18543c = bVarA.a(cVarA, "mac", "verify");
            }
        }
    }

    r() {
    }

    public static void f() {
        com.google.crypto.tink.h.n(f18540c);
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
