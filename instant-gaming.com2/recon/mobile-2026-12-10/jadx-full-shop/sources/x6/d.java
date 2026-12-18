package x6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f18481c;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f18482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f18483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f18484c;

        public d a() throws GeneralSecurityException {
            Integer num = this.f18482a;
            if (num == null) {
                throw new GeneralSecurityException("key size not set");
            }
            if (this.f18483b == null) {
                throw new GeneralSecurityException("tag size not set");
            }
            if (this.f18484c != null) {
                return new d(num.intValue(), this.f18483b.intValue(), this.f18484c);
            }
            throw new GeneralSecurityException("variant not set");
        }

        public b b(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i10 * 8)));
            }
            this.f18482a = Integer.valueOf(i10);
            return this;
        }

        public b c(int i10) throws GeneralSecurityException {
            if (i10 >= 10 && 16 >= i10) {
                this.f18483b = Integer.valueOf(i10);
                return this;
            }
            throw new GeneralSecurityException("Invalid tag size for AesCmacParameters: " + i10);
        }

        public b d(c cVar) {
            this.f18484c = cVar;
            return this;
        }

        private b() {
            this.f18482a = null;
            this.f18483b = null;
            this.f18484c = c.f18488e;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f18485b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f18486c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f18487d = new c("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f18488e = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18489a;

        private c(String str) {
            this.f18489a = str;
        }

        public String toString() {
            return this.f18489a;
        }
    }

    public static b a() {
        return new b();
    }

    public int b() {
        return this.f18480b;
    }

    public int c() {
        return this.f18479a;
    }

    public int d() {
        c cVar = this.f18481c;
        if (cVar == c.f18488e) {
            return b();
        }
        if (cVar != c.f18485b && cVar != c.f18486c && cVar != c.f18487d) {
            throw new IllegalStateException("Unknown variant");
        }
        int iB = b();
        return iB + 5;
    }

    public c e() {
        return this.f18481c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.c() == c() && dVar.d() == d() && dVar.e() == e();
    }

    public boolean f() {
        return this.f18481c != c.f18488e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f18479a), Integer.valueOf(this.f18480b), this.f18481c);
    }

    public String toString() {
        return "AES-CMAC Parameters (variant: " + this.f18481c + ", " + this.f18480b + "-byte tags, and " + this.f18479a + "-byte key)";
    }

    private d(int i10, int i11, c cVar) {
        this.f18479a = i10;
        this.f18480b = i11;
        this.f18481c = cVar;
    }
}
