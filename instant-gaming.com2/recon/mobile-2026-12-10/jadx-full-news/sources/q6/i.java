package q6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends q6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f16912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f16913d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f16914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f16915b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f16916c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f16917d;

        public i a() throws GeneralSecurityException {
            Integer num = this.f16914a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f16915b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f16917d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.f16916c != null) {
                return new i(num.intValue(), this.f16915b.intValue(), this.f16916c.intValue(), this.f16917d);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        public b b(int i10) throws GeneralSecurityException {
            if (i10 != 12 && i10 != 16) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i10)));
            }
            this.f16915b = Integer.valueOf(i10);
            return this;
        }

        public b c(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 24 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f16914a = Integer.valueOf(i10);
            return this;
        }

        public b d(int i10) throws GeneralSecurityException {
            if (i10 < 0 || i10 > 16) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be at most 16 bytes", Integer.valueOf(i10)));
            }
            this.f16916c = Integer.valueOf(i10);
            return this;
        }

        public b e(c cVar) {
            this.f16917d = cVar;
            return this;
        }

        private b() {
            this.f16914a = null;
            this.f16915b = null;
            this.f16916c = null;
            this.f16917d = c.f16920d;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f16918b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f16919c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f16920d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16921a;

        private c(String str) {
            this.f16921a = str;
        }

        public String toString() {
            return this.f16921a;
        }
    }

    public static b a() {
        return new b();
    }

    public int b() {
        return this.f16911b;
    }

    public int c() {
        return this.f16910a;
    }

    public int d() {
        return this.f16912c;
    }

    public c e() {
        return this.f16913d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return iVar.c() == c() && iVar.b() == b() && iVar.d() == d() && iVar.e() == e();
    }

    public boolean f() {
        return this.f16913d != c.f16920d;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f16910a), Integer.valueOf(this.f16911b), Integer.valueOf(this.f16912c), this.f16913d);
    }

    public String toString() {
        return "AesEax Parameters (variant: " + this.f16913d + ", " + this.f16911b + "-byte IV, " + this.f16912c + "-byte tag, and " + this.f16910a + "-byte key)";
    }

    private i(int i10, int i11, int i12, c cVar) {
        this.f16910a = i10;
        this.f16911b = i11;
        this.f16912c = i12;
        this.f16913d = cVar;
    }
}
