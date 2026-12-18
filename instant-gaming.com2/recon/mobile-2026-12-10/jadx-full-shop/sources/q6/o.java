package q6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class o extends q6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f16955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d7.b f16956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d7.a f16957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f16958d;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private q f16959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d7.b f16960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f16961c;

        private d7.a b() {
            if (this.f16959a.e() == q.c.f16973d) {
                return d7.a.a(new byte[0]);
            }
            if (this.f16959a.e() == q.c.f16972c) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f16961c.intValue()).array());
            }
            if (this.f16959a.e() == q.c.f16971b) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f16961c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesGcmParameters.Variant: " + this.f16959a.e());
        }

        public o a() throws GeneralSecurityException {
            q qVar = this.f16959a;
            if (qVar == null || this.f16960b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (qVar.c() != this.f16960b.b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f16959a.f() && this.f16961c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f16959a.f() && this.f16961c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new o(this.f16959a, this.f16960b, b(), this.f16961c);
        }

        public b c(Integer num) {
            this.f16961c = num;
            return this;
        }

        public b d(d7.b bVar) {
            this.f16960b = bVar;
            return this;
        }

        public b e(q qVar) {
            this.f16959a = qVar;
            return this;
        }

        private b() {
            this.f16959a = null;
            this.f16960b = null;
            this.f16961c = null;
        }
    }

    public static b a() {
        return new b();
    }

    private o(q qVar, d7.b bVar, d7.a aVar, Integer num) {
        this.f16955a = qVar;
        this.f16956b = bVar;
        this.f16957c = aVar;
        this.f16958d = num;
    }
}
