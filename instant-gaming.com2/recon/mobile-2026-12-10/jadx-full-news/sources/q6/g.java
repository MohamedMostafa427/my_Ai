package q6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends q6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f16897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d7.b f16898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d7.a f16899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f16900d;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private i f16901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d7.b f16902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f16903c;

        private d7.a b() {
            if (this.f16901a.e() == i.c.f16920d) {
                return d7.a.a(new byte[0]);
            }
            if (this.f16901a.e() == i.c.f16919c) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f16903c.intValue()).array());
            }
            if (this.f16901a.e() == i.c.f16918b) {
                return d7.a.a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f16903c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesEaxParameters.Variant: " + this.f16901a.e());
        }

        public g a() throws GeneralSecurityException {
            i iVar = this.f16901a;
            if (iVar == null || this.f16902b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (iVar.c() != this.f16902b.b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f16901a.f() && this.f16903c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f16901a.f() && this.f16903c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new g(this.f16901a, this.f16902b, b(), this.f16903c);
        }

        public b c(Integer num) {
            this.f16903c = num;
            return this;
        }

        public b d(d7.b bVar) {
            this.f16902b = bVar;
            return this;
        }

        public b e(i iVar) {
            this.f16901a = iVar;
            return this;
        }

        private b() {
            this.f16901a = null;
            this.f16902b = null;
            this.f16903c = null;
        }
    }

    public static b a() {
        return new b();
    }

    private g(i iVar, d7.b bVar, d7.a aVar, Integer num) {
        this.f16897a = iVar;
        this.f16898b = bVar;
        this.f16899c = aVar;
        this.f16900d = num;
    }
}
