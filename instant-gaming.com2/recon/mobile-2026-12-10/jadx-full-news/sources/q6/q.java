package q6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends q6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f16949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f16950d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f16951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f16952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f16953c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f16954d;

        public q a() throws GeneralSecurityException {
            Integer num = this.f16951a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f16954d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.f16952b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f16953c != null) {
                return new q(num.intValue(), this.f16952b.intValue(), this.f16953c.intValue(), this.f16954d);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        public b b(int i10) throws GeneralSecurityException {
            if (i10 <= 0) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be positive", Integer.valueOf(i10)));
            }
            this.f16952b = Integer.valueOf(i10);
            return this;
        }

        public b c(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 24 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f16951a = Integer.valueOf(i10);
            return this;
        }

        public b d(int i10) throws GeneralSecurityException {
            if (i10 != 12 && i10 != 13 && i10 != 14 && i10 != 15 && i10 != 16) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be one of the following: 12, 13, 14, 15 or 16 bytes", Integer.valueOf(i10)));
            }
            this.f16953c = Integer.valueOf(i10);
            return this;
        }

        public b e(c cVar) {
            this.f16954d = cVar;
            return this;
        }

        private b() {
            this.f16951a = null;
            this.f16952b = null;
            this.f16953c = null;
            this.f16954d = c.f16957d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f16955b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f16956c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f16957d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16958a;

        private c(String str) {
            this.f16958a = str;
        }

        public String toString() {
            return this.f16958a;
        }
    }

    public static b a() {
        return new b();
    }

    public int b() {
        return this.f16948b;
    }

    public int c() {
        return this.f16947a;
    }

    public int d() {
        return this.f16949c;
    }

    public c e() {
        return this.f16950d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return qVar.c() == c() && qVar.b() == b() && qVar.d() == d() && qVar.e() == e();
    }

    public boolean f() {
        return this.f16950d != c.f16957d;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f16947a), Integer.valueOf(this.f16948b), Integer.valueOf(this.f16949c), this.f16950d);
    }

    public String toString() {
        return "AesGcm Parameters (variant: " + this.f16950d + ", " + this.f16948b + "-byte IV, " + this.f16949c + "-byte tag, and " + this.f16947a + "-byte key)";
    }

    private q(int i10, int i11, int i12, c cVar) {
        this.f16947a = i10;
        this.f16948b = i11;
        this.f16949c = i12;
        this.f16950d = cVar;
    }
}
