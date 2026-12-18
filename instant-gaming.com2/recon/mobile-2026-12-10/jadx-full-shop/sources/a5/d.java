package a5;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f293c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f295b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f296a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f297b = 0;

        a() {
        }

        public d a() {
            return new d(this.f296a, this.f297b);
        }

        public a b(long j10) {
            this.f296a = j10;
            return this;
        }

        public a c(long j10) {
            this.f297b = j10;
            return this;
        }
    }

    d(long j10, long j11) {
        this.f294a = j10;
        this.f295b = j11;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f294a;
    }

    public long b() {
        return this.f295b;
    }
}
