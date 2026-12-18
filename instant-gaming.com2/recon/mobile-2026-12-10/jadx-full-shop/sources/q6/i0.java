package q6;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f16938a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f16939b = new a("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f16940c = new a("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f16941d = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16942a;

        private a(String str) {
            this.f16942a = str;
        }

        public String toString() {
            return this.f16942a;
        }
    }

    private i0(a aVar) {
        this.f16938a = aVar;
    }

    public static i0 a(a aVar) {
        return new i0(aVar);
    }

    public a b() {
        return this.f16938a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof i0) && ((i0) obj).b() == b();
    }

    public int hashCode() {
        return Objects.hashCode(this.f16938a);
    }

    public String toString() {
        return "XChaCha20Poly1305 Parameters (variant: " + this.f16938a + ")";
    }
}
