package q6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends q6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f16928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f16929d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f16930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f16931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f16932c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f16933d;

        public i a() throws GeneralSecurityException {
            Integer num = this.f16930a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f16931b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f16933d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.f16932c != null) {
                return new i(num.intValue(), this.f16931b.intValue(), this.f16932c.intValue(), this.f16933d);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        public b b(int i10) throws GeneralSecurityException {
            if (i10 != 12 && i10 != 16) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i10)));
            }
            this.f16931b = Integer.valueOf(i10);
            return this;
        }

        public b c(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 24 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f16930a = Integer.valueOf(i10);
            return this;
        }

        public b d(int i10) throws GeneralSecurityException {
            if (i10 < 0 || i10 > 16) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be at most 16 bytes", Integer.valueOf(i10)));
            }
            this.f16932c = Integer.valueOf(i10);
            return this;
        }

        public b e(c cVar) {
            this.f16933d = cVar;
            return this;
        }

        private b() {
            this.f16930a = null;
            this.f16931b = null;
            this.f16932c = null;
            this.f16933d = c.f16936d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f16934b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f16935c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f16936d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16937a;

        private c(String str) {
            this.f16937a = str;
        }

        public String toString() {
            return this.f16937a;
        }
    }

    public static b a() {
        return new b();
    }

    public int b() {
        return this.f16927b;
    }

    public int c() {
        return this.f16926a;
    }

    public int d() {
        return this.f16928c;
    }

    public c e() {
        return this.f16929d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return iVar.c() == c() && iVar.b() == b() && iVar.d() == d() && iVar.e() == e();
    }

    public boolean f() {
        return this.f16929d != c.f16936d;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f16926a), Integer.valueOf(this.f16927b), Integer.valueOf(this.f16928c), this.f16929d);
    }

    public String toString() {
        return "AesEax Parameters (variant: " + this.f16929d + ", " + this.f16927b + "-byte IV, " + this.f16928c + "-byte tag, and " + this.f16926a + "-byte key)";
    }

    private i(int i10, int i11, int i12, c cVar) {
        this.f16926a = i10;
        this.f16927b = i11;
        this.f16928c = i12;
        this.f16929d = cVar;
    }
}
