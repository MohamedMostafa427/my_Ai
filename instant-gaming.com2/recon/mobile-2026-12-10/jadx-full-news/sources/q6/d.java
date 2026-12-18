package q6;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class d implements p6.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f16885a = Logger.getLogger(d.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f16886b = new d();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class b implements p6.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.crypto.tink.g f16887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final z6.b.a f16888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final z6.b.a f16889c;

        @Override // p6.a
        public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            try {
                byte[] bArrA = c7.f.a(this.f16887a.e().b(), ((p6.a) this.f16887a.e().g()).a(bArr, bArr2));
                this.f16888b.b(this.f16887a.e().d(), bArr.length);
                return bArrA;
            } catch (GeneralSecurityException e10) {
                this.f16888b.a();
                throw e10;
            }
        }

        @Override // p6.a
        public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
                for (com.google.crypto.tink.g.c cVar : this.f16887a.f(bArrCopyOf)) {
                    try {
                        byte[] bArrB = ((p6.a) cVar.g()).b(bArrCopyOfRange, bArr2);
                        this.f16889c.b(cVar.d(), bArrCopyOfRange.length);
                        return bArrB;
                    } catch (GeneralSecurityException e10) {
                        d.f16885a.info("ciphertext prefix matches a key, but cannot decrypt: " + e10);
                    }
                }
            }
            for (com.google.crypto.tink.g.c cVar2 : this.f16887a.h()) {
                try {
                    byte[] bArrB2 = ((p6.a) cVar2.g()).b(bArr, bArr2);
                    this.f16889c.b(cVar2.d(), bArr.length);
                    return bArrB2;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f16889c.a();
            throw new GeneralSecurityException("decryption failed");
        }

        private b(com.google.crypto.tink.g gVar) {
            this.f16887a = gVar;
            if (!gVar.i()) {
                z6.b.a aVar = w6.f.f17945a;
                this.f16888b = aVar;
                this.f16889c = aVar;
            } else {
                z6.b bVarA = w6.g.b().a();
                z6.c cVarA = w6.f.a(gVar);
                this.f16888b = bVarA.a(cVarA, "aead", "encrypt");
                this.f16889c = bVarA.a(cVarA, "aead", "decrypt");
            }
        }
    }

    d() {
    }

    public static void e() {
        com.google.crypto.tink.h.n(f16886b);
    }

    @Override // p6.o
    public Class a() {
        return p6.a.class;
    }

    @Override // p6.o
    public Class b() {
        return p6.a.class;
    }

    @Override // p6.o
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public p6.a c(com.google.crypto.tink.g gVar) {
        return new b(gVar);
    }
}
