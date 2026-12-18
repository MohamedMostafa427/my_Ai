package q6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class o extends q6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f16939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d7.b f16940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d7.a f16941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f16942d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private q f16943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d7.b f16944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f16945c;

        private d7.a b() {
            if (this.f16943a.e() == q.c.f16957d) {
                return d7.a.a(new byte[0]);
            }
            if (this.f16943a.e() == q.c.f16956c) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f16945c.intValue()).array());
            }
            if (this.f16943a.e() == q.c.f16955b) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f16945c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesGcmParameters.Variant: " + this.f16943a.e());
        }

        public o a() throws GeneralSecurityException {
            q qVar = this.f16943a;
            if (qVar == null || this.f16944b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (qVar.c() != this.f16944b.b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f16943a.f() && this.f16945c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f16943a.f() && this.f16945c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new o(this.f16943a, this.f16944b, b(), this.f16945c);
        }

        public b c(Integer num) {
            this.f16945c = num;
            return this;
        }

        public b d(d7.b bVar) {
            this.f16944b = bVar;
            return this;
        }

        public b e(q qVar) {
            this.f16943a = qVar;
            return this;
        }

        private b() {
            this.f16943a = null;
            this.f16944b = null;
            this.f16945c = null;
        }
    }

    public static b a() {
        return new b();
    }

    private o(q qVar, d7.b bVar, d7.a aVar, Integer num) {
        this.f16939a = qVar;
        this.f16940b = bVar;
        this.f16941c = aVar;
        this.f16942d = num;
    }
}
