package q6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class v extends q6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f16990b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f16991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f16992b;

        public v a() throws GeneralSecurityException {
            Integer num = this.f16991a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f16992b != null) {
                return new v(num.intValue(), this.f16992b);
            }
            throw new GeneralSecurityException("Variant is not set");
        }

        public b b(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f16991a = Integer.valueOf(i10);
            return this;
        }

        public b c(c cVar) {
            this.f16992b = cVar;
            return this;
        }

        private b() {
            this.f16991a = null;
            this.f16992b = c.f16995d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f16993b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f16994c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f16995d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16996a;

        private c(String str) {
            this.f16996a = str;
        }

        public String toString() {
            return this.f16996a;
        }
    }

    public static b a() {
        return new b();
    }

    public int b() {
        return this.f16989a;
    }

    public c c() {
        return this.f16990b;
    }

    public boolean d() {
        return this.f16990b != c.f16995d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return vVar.b() == b() && vVar.c() == c();
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f16989a), this.f16990b);
    }

    public String toString() {
        return "AesGcmSiv Parameters (variant: " + this.f16990b + ", " + this.f16989a + "-byte key)";
    }

    private v(int i10, c cVar) {
        this.f16989a = i10;
        this.f16990b = cVar;
    }
}
