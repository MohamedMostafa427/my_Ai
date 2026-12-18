package a5;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e f303c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f305b;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f306a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f307b = 0;

        a() {
        }

        public e a() {
            return new e(this.f306a, this.f307b);
        }

        public a b(long j10) {
            this.f307b = j10;
            return this;
        }

        public a c(long j10) {
            this.f306a = j10;
            return this;
        }
    }

    e(long j10, long j11) {
        this.f304a = j10;
        this.f305b = j11;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f305b;
    }

    public long b() {
        return this.f304a;
    }
}
