package x6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class l extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f18508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f18510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f18511d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f18512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f18513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f18514c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f18515d;

        private static void f(int i10, c cVar) throws GeneralSecurityException {
            if (i10 < 10) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i10)));
            }
            if (cVar == c.f18516b) {
                if (i10 > 20) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", Integer.valueOf(i10)));
                }
                return;
            }
            if (cVar == c.f18517c) {
                if (i10 > 28) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", Integer.valueOf(i10)));
                }
                return;
            }
            if (cVar == c.f18518d) {
                if (i10 > 32) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", Integer.valueOf(i10)));
                }
            } else if (cVar == c.f18519e) {
                if (i10 > 48) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", Integer.valueOf(i10)));
                }
            } else {
                if (cVar != c.f18520f) {
                    throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
                }
                if (i10 > 64) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", Integer.valueOf(i10)));
                }
            }
        }

        public l a() throws GeneralSecurityException {
            Integer num = this.f18512a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.f18513b == null) {
                throw new GeneralSecurityException("tag size is not set");
            }
            if (this.f18514c == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            if (this.f18515d == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (num.intValue() < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", this.f18512a));
            }
            f(this.f18513b.intValue(), this.f18514c);
            return new l(this.f18512a.intValue(), this.f18513b.intValue(), this.f18515d, this.f18514c);
        }

        public b b(c cVar) {
            this.f18514c = cVar;
            return this;
        }

        public b c(int i10) {
            this.f18512a = Integer.valueOf(i10);
            return this;
        }

        public b d(int i10) {
            this.f18513b = Integer.valueOf(i10);
            return this;
        }

        public b e(d dVar) {
            this.f18515d = dVar;
            return this;
        }

        private b() {
            this.f18512a = null;
            this.f18513b = null;
            this.f18514c = null;
            this.f18515d = d.f18525e;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f18516b = new c("SHA1");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f18517c = new c("SHA224");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f18518d = new c("SHA256");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f18519e = new c("SHA384");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f18520f = new c("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18521a;

        private c(String str) {
            this.f18521a = str;
        }

        public String toString() {
            return this.f18521a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f18522b = new d("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f18523c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final d f18524d = new d("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final d f18525e = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18526a;

        private d(String str) {
            this.f18526a = str;
        }

        public String toString() {
            return this.f18526a;
        }
    }

    public static b a() {
        return new b();
    }

    public int b() {
        return this.f18509b;
    }

    public c c() {
        return this.f18511d;
    }

    public int d() {
        return this.f18508a;
    }

    public int e() {
        d dVar = this.f18510c;
        if (dVar == d.f18525e) {
            return b();
        }
        if (dVar != d.f18522b && dVar != d.f18523c && dVar != d.f18524d) {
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
        return this.f18510c;
    }

    public boolean g() {
        return this.f18510c != d.f18525e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f18508a), Integer.valueOf(this.f18509b), this.f18510c, this.f18511d);
    }

    public String toString() {
        return "HMAC Parameters (variant: " + this.f18510c + ", hashType: " + this.f18511d + ", " + this.f18509b + "-byte tags, and " + this.f18508a + "-byte key)";
    }

    private l(int i10, int i11, d dVar, c cVar) {
        this.f18508a = i10;
        this.f18509b = i11;
        this.f18510c = dVar;
        this.f18511d = cVar;
    }
}
