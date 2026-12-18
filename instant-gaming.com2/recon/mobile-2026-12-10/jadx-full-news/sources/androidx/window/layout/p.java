package androidx.window.layout;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public interface p extends k {

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0074a f5358b = new C0074a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f5359c = new a("VERTICAL");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f5360d = new a("HORIZONTAL");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5361a;

        /* JADX INFO: renamed from: androidx.window.layout.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class C0074a {
            public /* synthetic */ C0074a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private C0074a() {
            }
        }

        private a(String str) {
            this.f5361a = str;
        }

        public String toString() {
            return this.f5361a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f5362b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f5363c = new b("FLAT");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f5364d = new b("HALF_OPENED");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5365a;

        /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private a() {
            }
        }

        private b(String str) {
            this.f5365a = str;
        }

        public String toString() {
            return this.f5365a;
        }
    }

    boolean a();

    a b();
}
