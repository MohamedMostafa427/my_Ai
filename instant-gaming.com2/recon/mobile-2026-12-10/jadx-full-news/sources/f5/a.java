package f5;

/* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
/* JADX INFO: loaded from: classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f13315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f13316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f13317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f13318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f13319f;

    /* JADX INFO: compiled from: r8-map-id-e1c6f55ac485730347bd0a50f39895075f4465f320570ac22570ffed2288e77f */
    static final class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f13320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f13321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f13322c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f13323d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f13324e;

        b() {
        }

        @Override // f5.e.a
        e a() {
            String str = "";
            if (this.f13320a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f13321b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f13322c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f13323d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f13324e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new a(this.f13320a.longValue(), this.f13321b.intValue(), this.f13322c.intValue(), this.f13323d.longValue(), this.f13324e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // f5.e.a
        e.a b(int i10) {
            this.f13322c = Integer.valueOf(i10);
            return this;
        }

        @Override // f5.e.a
        e.a c(long j10) {
            this.f13323d = Long.valueOf(j10);
            return this;
        }

        @Override // f5.e.a
        e.a d(int i10) {
            this.f13321b = Integer.valueOf(i10);
            return this;
        }

        @Override // f5.e.a
        e.a e(int i10) {
            this.f13324e = Integer.valueOf(i10);
            return this;
        }

        @Override // f5.e.a
        e.a f(long j10) {
            this.f13320a = Long.valueOf(j10);
            return this;
        }
    }

    @Override // f5.e
    int b() {
        return this.f13317d;
    }

    @Override // f5.e
    long c() {
        return this.f13318e;
    }

    @Override // f5.e
    int d() {
        return this.f13316c;
    }

    @Override // f5.e
    int e() {
        return this.f13319f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f13315b == eVar.f() && this.f13316c == eVar.d() && this.f13317d == eVar.b() && this.f13318e == eVar.c() && this.f13319f == eVar.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // f5.e
    long f() {
        return this.f13315b;
    }

    public int hashCode() {
        long j10 = this.f13315b;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f13316c) * 1000003) ^ this.f13317d) * 1000003;
        long j11 = this.f13318e;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f13319f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f13315b + ", loadBatchSize=" + this.f13316c + ", criticalSectionEnterTimeoutMs=" + this.f13317d + ", eventCleanUpAge=" + this.f13318e + ", maxBlobByteSizePerRow=" + this.f13319f + "}";
    }

    private a(long j10, int i10, int i11, long j11, int i12) {
        this.f13315b = j10;
        this.f13316c = i10;
        this.f13317d = i11;
        this.f13318e = j11;
        this.f13319f = i12;
    }
}
