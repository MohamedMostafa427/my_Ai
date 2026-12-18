package q6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends q6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f16913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d7.b f16914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d7.a f16915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f16916d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private i f16917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d7.b f16918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f16919c;

        private d7.a b() {
            if (this.f16917a.e() == i.c.f16936d) {
                return d7.a.a(new byte[0]);
            }
            if (this.f16917a.e() == i.c.f16935c) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f16919c.intValue()).array());
            }
            if (this.f16917a.e() == i.c.f16934b) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f16919c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesEaxParameters.Variant: " + this.f16917a.e());
        }

        public g a() throws GeneralSecurityException {
            i iVar = this.f16917a;
            if (iVar == null || this.f16918b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (iVar.c() != this.f16918b.b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f16917a.f() && this.f16919c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f16917a.f() && this.f16919c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new g(this.f16917a, this.f16918b, b(), this.f16919c);
        }

        public b c(Integer num) {
            this.f16919c = num;
            return this;
        }

        public b d(d7.b bVar) {
            this.f16918b = bVar;
            return this;
        }

        public b e(i iVar) {
            this.f16917a = iVar;
            return this;
        }

        private b() {
            this.f16917a = null;
            this.f16918b = null;
            this.f16919c = null;
        }
    }

    public static b a() {
        return new b();
    }

    private g(i iVar, d7.b bVar, d7.a aVar, Integer num) {
        this.f16913a = iVar;
        this.f16914b = bVar;
        this.f16915c = aVar;
        this.f16916d = num;
    }
}
