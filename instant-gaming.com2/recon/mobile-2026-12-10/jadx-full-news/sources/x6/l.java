package x6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class l extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f18494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f18495d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f18496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f18497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f18498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f18499d;

        private static void f(int i10, c cVar) throws GeneralSecurityException {
            if (i10 < 10) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i10)));
            }
            if (cVar == c.f18500b) {
                if (i10 > 20) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", Integer.valueOf(i10)));
                }
                return;
            }
            if (cVar == c.f18501c) {
                if (i10 > 28) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", Integer.valueOf(i10)));
                }
                return;
            }
            if (cVar == c.f18502d) {
                if (i10 > 32) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", Integer.valueOf(i10)));
                }
            } else if (cVar == c.f18503e) {
                if (i10 > 48) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", Integer.valueOf(i10)));
                }
            } else {
                if (cVar != c.f18504f) {
                    throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
                }
                if (i10 > 64) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", Integer.valueOf(i10)));
                }
            }
        }

        public l a() throws GeneralSecurityException {
            Integer num = this.f18496a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.f18497b == null) {
                throw new GeneralSecurityException("tag size is not set");
            }
            if (this.f18498c == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            if (this.f18499d == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (num.intValue() < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", this.f18496a));
            }
            f(this.f18497b.intValue(), this.f18498c);
            return new l(this.f18496a.intValue(), this.f18497b.intValue(), this.f18499d, this.f18498c);
        }

        public b b(c cVar) {
            this.f18498c = cVar;
            return this;
        }

        public b c(int i10) {
            this.f18496a = Integer.valueOf(i10);
            return this;
        }

        public b d(int i10) {
            this.f18497b = Integer.valueOf(i10);
            return this;
        }

        public b e(d dVar) {
            this.f18499d = dVar;
            return this;
        }

        private b() {
            this.f18496a = null;
            this.f18497b = null;
            this.f18498c = null;
            this.f18499d = d.f18509e;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f18500b = new c("SHA1");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f18501c = new c("SHA224");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f18502d = new c("SHA256");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f18503e = new c("SHA384");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f18504f = new c("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18505a;

        private c(String str) {
            this.f18505a = str;
        }

        public String toString() {
            return this.f18505a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f18506b = new d("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f18507c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f18508d = new d("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d f18509e = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18510a;

        private d(String str) {
            this.f18510a = str;
        }

        public String toString() {
            return this.f18510a;
        }
    }

    public static b a() {
        return new b();
    }

    public int b() {
        return this.f18493b;
    }

    public c c() {
        return this.f18495d;
    }

    public int d() {
        return this.f18492a;
    }

    public int e() {
        d dVar = this.f18494c;
        if (dVar == d.f18509e) {
            return b();
        }
        if (dVar != d.f18506b && dVar != d.f18507c && dVar != d.f18508d) {
            throw new IllegalStateException("Unknown variant");
        }
        int iB = b();
        return iB + 5;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return lVar.d() == d() && lVar.e() == e() && lVar.f() == f() && lVar.c() == c();
    }

    public d f() {
        return this.f18494c;
    }

    public boolean g() {
        return this.f18494c != d.f18509e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f18492a), Integer.valueOf(this.f18493b), this.f18494c, this.f18495d);
    }

    public String toString() {
        return "HMAC Parameters (variant: " + this.f18494c + ", hashType: " + this.f18495d + ", " + this.f18493b + "-byte tags, and " + this.f18492a + "-byte key)";
    }

    private l(int i10, int i11, d dVar, c cVar) {
        this.f18492a = i10;
        this.f18493b = i11;
        this.f18494c = dVar;
        this.f18495d = cVar;
    }
}
