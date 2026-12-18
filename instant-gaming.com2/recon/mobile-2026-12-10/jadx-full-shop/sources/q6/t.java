package q6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends q6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f16981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d7.b f16982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d7.a f16983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f16984d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private v f16985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d7.b f16986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f16987c;

        private d7.a b() {
            if (this.f16985a.c() == v.c.f16995d) {
                return d7.a.a(new byte[0]);
            }
            if (this.f16985a.c() == v.c.f16994c) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f16987c.intValue()).array());
            }
            if (this.f16985a.c() == v.c.f16993b) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f16987c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: " + this.f16985a.c());
        }

        public t a() throws GeneralSecurityException {
            v vVar = this.f16985a;
            if (vVar == null || this.f16986b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (vVar.b() != this.f16986b.b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f16985a.d() && this.f16987c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f16985a.d() && this.f16987c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new t(this.f16985a, this.f16986b, b(), this.f16987c);
        }

        public b c(Integer num) {
            this.f16987c = num;
            return this;
        }

        public b d(d7.b bVar) {
            this.f16986b = bVar;
            return this;
        }

        public b e(v vVar) {
            this.f16985a = vVar;
            return this;
        }

        private b() {
            this.f16985a = null;
            this.f16986b = null;
            this.f16987c = null;
        }
    }

    public static b a() {
        return new b();
    }

    private t(v vVar, d7.b bVar, d7.a aVar, Integer num) {
        this.f16981a = vVar;
        this.f16982b = bVar;
        this.f16983c = aVar;
        this.f16984d = num;
    }
}
