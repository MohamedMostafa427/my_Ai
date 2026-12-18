package androidx.window.layout;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public interface p extends k {

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0074a f5353b = new C0074a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f5354c = new a("VERTICAL");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f5355d = new a("HORIZONTAL");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5356a;

        /* JADX INFO: renamed from: androidx.window.layout.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class C0074a {
            public /* synthetic */ C0074a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private C0074a() {
            }
        }

        private a(String str) {
            this.f5356a = str;
        }

        public String toString() {
            return this.f5356a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f5357b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f5358c = new b("FLAT");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f5359d = new b("HALF_OPENED");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5360a;

        /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.f fVar) {
                this();
            }

            private a() {
            }
        }

        private b(String str) {
            this.f5360a = str;
        }

        public String toString() {
            return this.f5360a;
        }
    }

    boolean a();

    a b();
}
