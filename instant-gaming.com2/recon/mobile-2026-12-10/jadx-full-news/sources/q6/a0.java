package q6;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f16874a;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f16875b = new a("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f16876c = new a("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f16877d = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f16878a;

        private a(String str) {
            this.f16878a = str;
        }

        public String toString() {
            return this.f16878a;
        }
    }

    private a0(a aVar) {
        this.f16874a = aVar;
    }

    public static a0 a(a aVar) {
        return new a0(aVar);
    }

    public a b() {
        return this.f16874a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof a0) && ((a0) obj).b() == b();
    }

    public int hashCode() {
        return Objects.hashCode(this.f16874a);
    }

    public String toString() {
        return "ChaCha20Poly1305 Parameters (variant: " + this.f16874a + ")";
    }
}
