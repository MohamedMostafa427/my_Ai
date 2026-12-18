package a5;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e f298c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f300b;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f301a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f302b = 0;

        a() {
        }

        public e a() {
            return new e(this.f301a, this.f302b);
        }

        public a b(long j10) {
            this.f302b = j10;
            return this;
        }

        public a c(long j10) {
            this.f301a = j10;
            return this;
        }
    }

    e(long j10, long j11) {
        this.f299a = j10;
        this.f300b = j11;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f300b;
    }

    public long b() {
        return this.f299a;
    }
}
