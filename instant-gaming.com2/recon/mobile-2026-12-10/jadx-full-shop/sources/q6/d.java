package q6;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class d implements p6.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f16901a = Logger.getLogger(d.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f16902b = new d();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class b implements p6.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.crypto.tink.g f16903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final z6.b.a f16904b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final z6.b.a f16905c;

        @Override // p6.a
        public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            try {
                byte[] bArrA = c7.f.a(this.f16903a.e().b(), ((p6.a) this.f16903a.e().g()).a(bArr, bArr2));
                this.f16904b.b(this.f16903a.e().d(), bArr.length);
                return bArrA;
            } catch (GeneralSecurityException e10) {
                this.f16904b.a();
                throw e10;
            }
        }

        @Override // p6.a
        public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
                for (com.google.crypto.tink.g.c cVar : this.f16903a.f(bArrCopyOf)) {
                    try {
                        byte[] bArrB = ((p6.a) cVar.g()).b(bArrCopyOfRange, bArr2);
                        this.f16905c.b(cVar.d(), bArrCopyOfRange.length);
                        return bArrB;
                    } catch (GeneralSecurityException e10) {
                        d.f16901a.info("ciphertext prefix matches a key, but cannot decrypt: " + e10);
                    }
                }
            }
            for (com.google.crypto.tink.g.c cVar2 : this.f16903a.h()) {
                try {
                    byte[] bArrB2 = ((p6.a) cVar2.g()).b(bArr, bArr2);
                    this.f16905c.b(cVar2.d(), bArr.length);
                    return bArrB2;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f16905c.a();
            throw new GeneralSecurityException("decryption failed");
        }

        private b(com.google.crypto.tink.g gVar) {
            this.f16903a = gVar;
            if (!gVar.i()) {
                z6.b.a aVar = w6.f.f17960a;
                this.f16904b = aVar;
                this.f16905c = aVar;
            } else {
                z6.b bVarA = w6.g.b().a();
                z6.c cVarA = w6.f.a(gVar);
                this.f16904b = bVarA.a(cVarA, "aead", "encrypt");
                this.f16905c = bVarA.a(cVarA, "aead", "decrypt");
            }
        }
    }

    d() {
    }

    public static void e() {
        com.google.crypto.tink.h.n(f16902b);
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
