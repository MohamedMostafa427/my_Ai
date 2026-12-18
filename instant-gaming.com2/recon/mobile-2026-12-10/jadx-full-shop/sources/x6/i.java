package x6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f18498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d7.b f18499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d7.a f18500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f18501d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private l f18502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d7.b f18503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f18504c;

        private d7.a b() {
            if (this.f18502a.f() == l.d.f18525e) {
                return d7.a.a(new byte[0]);
            }
            if (this.f18502a.f() == l.d.f18524d || this.f18502a.f() == l.d.f18523c) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f18504c.intValue()).array());
            }
            if (this.f18502a.f() == l.d.f18522b) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f18504c.intValue()).array());
            }
            throw new IllegalStateException("Unknown HmacParameters.Variant: " + this.f18502a.f());
        }

        public i a() throws GeneralSecurityException {
            l lVar = this.f18502a;
            if (lVar == null || this.f18503b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (lVar.d() != this.f18503b.b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f18502a.g() && this.f18504c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f18502a.g() && this.f18504c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new i(this.f18502a, this.f18503b, b(), this.f18504c);
        }

        public b c(Integer num) {
            this.f18504c = num;
            return this;
        }

        public b d(d7.b bVar) {
            this.f18503b = bVar;
            return this;
        }

        public b e(l lVar) {
            this.f18502a = lVar;
            return this;
        }

        private b() {
            this.f18502a = null;
            this.f18503b = null;
            this.f18504c = null;
        }
    }

    public static b c() {
        return new b();
    }

    @Override // x6.p
    public d7.a a() {
        return this.f18500c;
    }

    @Override // x6.p
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public l b() {
        return this.f18498a;
    }

    private i(l lVar, d7.b bVar, d7.a aVar, Integer num) {
        this.f18498a = lVar;
        this.f18499b = bVar;
        this.f18500c = aVar;
        this.f18501d = num;
    }
}
