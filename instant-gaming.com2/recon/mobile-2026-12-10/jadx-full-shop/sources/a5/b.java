package a5;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f285b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f286a;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f287a = null;

        a() {
        }

        public b a() {
            return new b(this.f287a);
        }

        public a b(d dVar) {
            this.f287a = dVar;
            return this;
        }
    }

    b(d dVar) {
        this.f286a = dVar;
    }

    public static a b() {
        return new a();
    }

    public d a() {
        return this.f286a;
    }
}
