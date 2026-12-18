package u6;

import com.google.crypto.tink.g;
import com.google.crypto.tink.h;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.logging.Logger;
import p6.d;
import p6.o;
import w6.f;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public class c implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f17661a = Logger.getLogger(c.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f17662b = new c();

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    private static class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f17663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final z6.b.a f17664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final z6.b.a f17665c;

        public a(g gVar) {
            this.f17663a = gVar;
            if (!gVar.i()) {
                z6.b.a aVar = f.f17960a;
                this.f17664b = aVar;
                this.f17665c = aVar;
            } else {
                z6.b bVarA = w6.g.b().a();
                z6.c cVarA = f.a(gVar);
                this.f17664b = bVarA.a(cVarA, "daead", "encrypt");
                this.f17665c = bVarA.a(cVarA, "daead", "decrypt");
            }
        }

        @Override // p6.d
        public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            try {
                byte[] bArrA = c7.f.a(this.f17663a.e().b(), ((d) this.f17663a.e().g()).a(bArr, bArr2));
                this.f17664b.b(this.f17663a.e().d(), bArr.length);
                return bArrA;
            } catch (GeneralSecurityException e10) {
                this.f17664b.a();
                throw e10;
            }
        }

        @Override // p6.d
        public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
                for (g.c cVar : this.f17663a.f(bArrCopyOf)) {
                    try {
                        byte[] bArrB = ((d) cVar.g()).b(bArrCopyOfRange, bArr2);
                        this.f17665c.b(cVar.d(), bArrCopyOfRange.length);
                        return bArrB;
                    } catch (GeneralSecurityException e10) {
                        c.f17661a.info("ciphertext prefix matches a key, but cannot decrypt: " + e10);
                    }
                }
            }
            for (g.c cVar2 : this.f17663a.h()) {
                try {
                    byte[] bArrB2 = ((d) cVar2.g()).b(bArr, bArr2);
                    this.f17665c.b(cVar2.d(), bArr.length);
                    return bArrB2;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f17665c.a();
            throw new GeneralSecurityException("decryption failed");
        }
    }

    c() {
    }

    public static void e() {
        h.n(f17662b);
    }

    @Override // p6.o
    public Class a() {
        return d.class;
    }

    @Override // p6.o
    public Class b() {
        return d.class;
    }

    @Override // p6.o
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public d c(g gVar) {
        return new a(gVar);
    }
}
