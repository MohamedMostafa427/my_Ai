package q6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends q6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f16965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f16966d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f16967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f16968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f16969c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f16970d;

        public q a() throws GeneralSecurityException {
            Integer num = this.f16967a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f16970d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.f16968b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f16969c != null) {
                return new q(num.intValue(), this.f16968b.intValue(), this.f16969c.intValue(), this.f16970d);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        public b b(int i10) throws GeneralSecurityException {
            if (i10 <= 0) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be positive", Integer.valueOf(i10)));
            }
            this.f16968b = Integer.valueOf(i10);
            return this;
        }

        public b c(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 24 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f16967a = Integer.valueOf(i10);
            return this;
        }

        public b d(int i10) throws GeneralSecurityException {
            if (i10 != 12 && i10 != 13 && i10 != 14 && i10 != 15 && i10 != 16) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be one of the following: 12, 13, 14, 15 or 16 bytes", Integer.valueOf(i10)));
            }
            this.f16969c = Integer.valueOf(i10);
            return this;
        }

        public b e(c cVar) {
            this.f16970d = cVar;
            return this;
        }

        private b() {
            this.f16967a = null;
            this.f16968b = null;
            this.f16969c = null;
            this.f16970d = c.f16973d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f16971b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f16972c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f16973d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16974a;

        private c(String str) {
            this.f16974a = str;
        }

        public String toString() {
            return this.f16974a;
        }
    }

    public static b a() {
        return new b();
    }

    public int b() {
        return this.f16964b;
    }

    public int c() {
        return this.f16963a;
    }

    public int d() {
        return this.f16965c;
    }

    public c e() {
        return this.f16966d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return qVar.c() == c() && qVar.b() == b() && qVar.d() == d() && qVar.e() == e();
    }

    public boolean f() {
        return this.f16966d != c.f16973d;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f16963a), Integer.valueOf(this.f16964b), Integer.valueOf(this.f16965c), this.f16966d);
    }

    public String toString() {
        return "AesGcm Parameters (variant: " + this.f16966d + ", " + this.f16964b + "-byte IV, " + this.f16965c + "-byte tag, and " + this.f16963a + "-byte key)";
    }

    private q(int i10, int i11, int i12, c cVar) {
        this.f16963a = i10;
        this.f16964b = i11;
        this.f16965c = i12;
        this.f16966d = cVar;
    }
}
