package q6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class v extends q6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f16974b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f16975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f16976b;

        public v a() throws GeneralSecurityException {
            Integer num = this.f16975a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f16976b != null) {
                return new v(num.intValue(), this.f16976b);
            }
            throw new GeneralSecurityException("Variant is not set");
        }

        public b b(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f16975a = Integer.valueOf(i10);
            return this;
        }

        public b c(c cVar) {
            this.f16976b = cVar;
            return this;
        }

        private b() {
            this.f16975a = null;
            this.f16976b = c.f16979d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f16977b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f16978c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f16979d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16980a;

        private c(String str) {
            this.f16980a = str;
        }

        public String toString() {
            return this.f16980a;
        }
    }

    public static b a() {
        return new b();
    }

    public int b() {
        return this.f16973a;
    }

    public c c() {
        return this.f16974b;
    }

    public boolean d() {
        return this.f16974b != c.f16979d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return vVar.b() == b() && vVar.c() == c();
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f16973a), this.f16974b);
    }

    public String toString() {
        return "AesGcmSiv Parameters (variant: " + this.f16974b + ", " + this.f16973a + "-byte key)";
    }

    private v(int i10, c cVar) {
        this.f16973a = i10;
        this.f16974b = cVar;
    }
}
