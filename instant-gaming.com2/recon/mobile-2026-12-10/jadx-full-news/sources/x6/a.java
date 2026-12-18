package x6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f18454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d7.b f18455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d7.a f18456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f18457d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f18458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d7.b f18459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f18460c;

        private d7.a b() {
            if (this.f18458a.e() == d.c.f18472e) {
                return d7.a.a(new byte[0]);
            }
            if (this.f18458a.e() == d.c.f18471d || this.f18458a.e() == d.c.f18470c) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f18460c.intValue()).array());
            }
            if (this.f18458a.e() == d.c.f18469b) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f18460c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: " + this.f18458a.e());
        }

        public a a() throws GeneralSecurityException {
            d dVar = this.f18458a;
            if (dVar == null || this.f18459b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (dVar.c() != this.f18459b.b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f18458a.f() && this.f18460c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f18458a.f() && this.f18460c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new a(this.f18458a, this.f18459b, b(), this.f18460c);
        }

        public b c(d7.b bVar) {
            this.f18459b = bVar;
            return this;
        }

        public b d(Integer num) {
            this.f18460c = num;
            return this;
        }

        public b e(d dVar) {
            this.f18458a = dVar;
            return this;
        }

        private b() {
            this.f18458a = null;
            this.f18459b = null;
            this.f18460c = null;
        }
    }

    public static b c() {
        return new b();
    }

    @Override // x6.p
    public d7.a a() {
        return this.f18456c;
    }

    @Override // x6.p
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public d b() {
        return this.f18454a;
    }

    private a(d dVar, d7.b bVar, d7.a aVar, Integer num) {
        this.f18454a = dVar;
        this.f18455b = bVar;
        this.f18456c = aVar;
        this.f18457d = num;
    }
}
