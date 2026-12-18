package x6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f18470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d7.b f18471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d7.a f18472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f18473d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f18474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d7.b f18475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f18476c;

        private d7.a b() {
            if (this.f18474a.e() == d.c.f18488e) {
                return d7.a.a(new byte[0]);
            }
            if (this.f18474a.e() == d.c.f18487d || this.f18474a.e() == d.c.f18486c) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f18476c.intValue()).array());
            }
            if (this.f18474a.e() == d.c.f18485b) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f18476c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: " + this.f18474a.e());
        }

        public a a() throws GeneralSecurityException {
            d dVar = this.f18474a;
            if (dVar == null || this.f18475b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (dVar.c() != this.f18475b.b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f18474a.f() && this.f18476c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f18474a.f() && this.f18476c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new a(this.f18474a, this.f18475b, b(), this.f18476c);
        }

        public b c(d7.b bVar) {
            this.f18475b = bVar;
            return this;
        }

        public b d(Integer num) {
            this.f18476c = num;
            return this;
        }

        public b e(d dVar) {
            this.f18474a = dVar;
            return this;
        }

        private b() {
            this.f18474a = null;
            this.f18475b = null;
            this.f18476c = null;
        }
    }

    public static b c() {
        return new b();
    }

    @Override // x6.p
    public d7.a a() {
        return this.f18472c;
    }

    @Override // x6.p
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public d b() {
        return this.f18470a;
    }

    private a(d dVar, d7.b bVar, d7.a aVar, Integer num) {
        this.f18470a = dVar;
        this.f18471b = bVar;
        this.f18472c = aVar;
        this.f18473d = num;
    }
}
