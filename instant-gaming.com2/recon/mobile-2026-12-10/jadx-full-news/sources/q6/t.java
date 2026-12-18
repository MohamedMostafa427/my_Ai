package q6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends q6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f16965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d7.b f16966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d7.a f16967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f16968d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private v f16969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d7.b f16970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f16971c;

        private d7.a b() {
            if (this.f16969a.c() == v.c.f16979d) {
                return d7.a.a(new byte[0]);
            }
            if (this.f16969a.c() == v.c.f16978c) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f16971c.intValue()).array());
            }
            if (this.f16969a.c() == v.c.f16977b) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f16971c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: " + this.f16969a.c());
        }

        public t a() throws GeneralSecurityException {
            v vVar = this.f16969a;
            if (vVar == null || this.f16970b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (vVar.b() != this.f16970b.b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f16969a.d() && this.f16971c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f16969a.d() && this.f16971c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new t(this.f16969a, this.f16970b, b(), this.f16971c);
        }

        public b c(Integer num) {
            this.f16971c = num;
            return this;
        }

        public b d(d7.b bVar) {
            this.f16970b = bVar;
            return this;
        }

        public b e(v vVar) {
            this.f16969a = vVar;
            return this;
        }

        private b() {
            this.f16969a = null;
            this.f16970b = null;
            this.f16971c = null;
        }
    }

    public static b a() {
        return new b();
    }

    private t(v vVar, d7.b bVar, d7.a aVar, Integer num) {
        this.f16965a = vVar;
        this.f16966b = bVar;
        this.f16967c = aVar;
        this.f16968d = num;
    }
}
