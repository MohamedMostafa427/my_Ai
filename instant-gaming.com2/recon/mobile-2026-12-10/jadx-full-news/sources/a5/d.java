package a5;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f298c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f300b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f301a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f302b = 0;

        a() {
        }

        public d a() {
            return new d(this.f301a, this.f302b);
        }

        public a b(long j10) {
            this.f301a = j10;
            return this;
        }

        public a c(long j10) {
            this.f302b = j10;
            return this;
        }
    }

    d(long j10, long j11) {
        this.f299a = j10;
        this.f300b = j11;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f299a;
    }

    public long b() {
        return this.f300b;
    }
}
