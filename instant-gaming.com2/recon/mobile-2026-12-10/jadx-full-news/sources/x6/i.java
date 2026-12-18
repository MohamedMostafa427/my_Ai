package x6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f18482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d7.b f18483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d7.a f18484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f18485d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private l f18486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d7.b f18487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f18488c;

        private d7.a b() {
            if (this.f18486a.f() == l.d.f18509e) {
                return d7.a.a(new byte[0]);
            }
            if (this.f18486a.f() == l.d.f18508d || this.f18486a.f() == l.d.f18507c) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f18488c.intValue()).array());
            }
            if (this.f18486a.f() == l.d.f18506b) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f18488c.intValue()).array());
            }
            throw new IllegalStateException("Unknown HmacParameters.Variant: " + this.f18486a.f());
        }

        public i a() throws GeneralSecurityException {
            l lVar = this.f18486a;
            if (lVar == null || this.f18487b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (lVar.d() != this.f18487b.b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f18486a.g() && this.f18488c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f18486a.g() && this.f18488c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new i(this.f18486a, this.f18487b, b(), this.f18488c);
        }

        public b c(Integer num) {
            this.f18488c = num;
            return this;
        }

        public b d(d7.b bVar) {
            this.f18487b = bVar;
            return this;
        }

        public b e(l lVar) {
            this.f18486a = lVar;
            return this;
        }

        private b() {
            this.f18486a = null;
            this.f18487b = null;
            this.f18488c = null;
        }
    }

    public static b c() {
        return new b();
    }

    @Override // x6.p
    public d7.a a() {
        return this.f18484c;
    }

    @Override // x6.p
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public l b() {
        return this.f18482a;
    }

    private i(l lVar, d7.b bVar, d7.a aVar, Integer num) {
        this.f18482a = lVar;
        this.f18483b = bVar;
        this.f18484c = aVar;
        this.f18485d = num;
    }
}
