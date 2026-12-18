package x6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f18465c;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f18466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f18467b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f18468c;

        public d a() throws GeneralSecurityException {
            Integer num = this.f18466a;
            if (num == null) {
                throw new GeneralSecurityException("key size not set");
            }
            if (this.f18467b == null) {
                throw new GeneralSecurityException("tag size not set");
            }
            if (this.f18468c != null) {
                return new d(num.intValue(), this.f18467b.intValue(), this.f18468c);
            }
            throw new GeneralSecurityException("variant not set");
        }

        public b b(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i10 * 8)));
            }
            this.f18466a = Integer.valueOf(i10);
            return this;
        }

        public b c(int i10) throws GeneralSecurityException {
            if (i10 >= 10 && 16 >= i10) {
                this.f18467b = Integer.valueOf(i10);
                return this;
            }
            throw new GeneralSecurityException("Invalid tag size for AesCmacParameters: " + i10);
        }

        public b d(c cVar) {
            this.f18468c = cVar;
            return this;
        }

        private b() {
            this.f18466a = null;
            this.f18467b = null;
            this.f18468c = c.f18472e;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f18469b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f18470c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f18471d = new c("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f18472e = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18473a;

        private c(String str) {
            this.f18473a = str;
        }

        public String toString() {
            return this.f18473a;
        }
    }

    public static b a() {
        return new b();
    }

    public int b() {
        return this.f18464b;
    }

    public int c() {
        return this.f18463a;
    }

    public int d() {
        c cVar = this.f18465c;
        if (cVar == c.f18472e) {
            return b();
        }
        if (cVar != c.f18469b && cVar != c.f18470c && cVar != c.f18471d) {
            throw new IllegalStateException("Unknown variant");
        }
        int iB = b();
        return iB + 5;
    }

    public c e() {
        return this.f18465c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.c() == c() && dVar.d() == d() && dVar.e() == e();
    }

    public boolean f() {
        return this.f18465c != c.f18472e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f18463a), Integer.valueOf(this.f18464b), this.f18465c);
    }

    public String toString() {
        return "AES-CMAC Parameters (variant: " + this.f18465c + ", " + this.f18464b + "-byte tags, and " + this.f18463a + "-byte key)";
    }

    private d(int i10, int i11, c cVar) {
        this.f18463a = i10;
        this.f18464b = i11;
        this.f18465c = cVar;
    }
}
