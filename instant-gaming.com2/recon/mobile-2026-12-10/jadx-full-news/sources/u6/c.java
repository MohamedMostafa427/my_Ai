package u6;

import com.google.crypto.tink.g;
import com.google.crypto.tink.h;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.logging.Logger;
import p6.d;
import p6.o;
import w6.f;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public class c implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f17646a = Logger.getLogger(c.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f17647b = new c();

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    private static class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f17648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final z6.b.a f17649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final z6.b.a f17650c;

        public a(g gVar) {
            this.f17648a = gVar;
            if (!gVar.i()) {
                z6.b.a aVar = f.f17945a;
                this.f17649b = aVar;
                this.f17650c = aVar;
            } else {
                z6.b bVarA = w6.g.b().a();
                z6.c cVarA = f.a(gVar);
                this.f17649b = bVarA.a(cVarA, "daead", "encrypt");
                this.f17650c = bVarA.a(cVarA, "daead", "decrypt");
            }
        }

        @Override // p6.d
        public byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            try {
                byte[] bArrA = c7.f.a(this.f17648a.e().b(), ((d) this.f17648a.e().g()).a(bArr, bArr2));
                this.f17649b.b(this.f17648a.e().d(), bArr.length);
                return bArrA;
            } catch (GeneralSecurityException e10) {
                this.f17649b.a();
                throw e10;
            }
        }

        @Override // p6.d
        public byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
                for (g.c cVar : this.f17648a.f(bArrCopyOf)) {
                    try {
                        byte[] bArrB = ((d) cVar.g()).b(bArrCopyOfRange, bArr2);
                        this.f17650c.b(cVar.d(), bArrCopyOfRange.length);
                        return bArrB;
                    } catch (GeneralSecurityException e10) {
                        c.f17646a.info("ciphertext prefix matches a key, but cannot decrypt: " + e10);
                    }
                }
            }
            for (g.c cVar2 : this.f17648a.h()) {
                try {
                    byte[] bArrB2 = ((d) cVar2.g()).b(bArr, bArr2);
                    this.f17650c.b(cVar2.d(), bArr.length);
                    return bArrB2;
                } catch (GeneralSecurityException unused) {
                }
            }
            this.f17650c.a();
            throw new GeneralSecurityException("decryption failed");
        }
    }

    c() {
    }

    public static void e() {
        h.n(f17647b);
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
