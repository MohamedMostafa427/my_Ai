package f5;

/* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
/* JADX INFO: loaded from: classes.dex */
final class a extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f13332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f13333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f13334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f13335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f13336f;

    /* JADX INFO: compiled from: r8-map-id-77eeec36c51623496f03e31b2911a7230b7c895a75907ab14cee8adc2b4a3c83 */
    static final class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f13337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f13338b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f13339c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f13340d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f13341e;

        b() {
        }

        @Override // f5.e.a
        e a() {
            String str = "";
            if (this.f13337a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f13338b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f13339c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f13340d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f13341e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new a(this.f13337a.longValue(), this.f13338b.intValue(), this.f13339c.intValue(), this.f13340d.longValue(), this.f13341e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // f5.e.a
        e.a b(int i10) {
            this.f13339c = Integer.valueOf(i10);
            return this;
        }

        @Override // f5.e.a
        e.a c(long j10) {
            this.f13340d = Long.valueOf(j10);
            return this;
        }

        @Override // f5.e.a
        e.a d(int i10) {
            this.f13338b = Integer.valueOf(i10);
            return this;
        }

        @Override // f5.e.a
        e.a e(int i10) {
            this.f13341e = Integer.valueOf(i10);
            return this;
        }

        @Override // f5.e.a
        e.a f(long j10) {
            this.f13337a = Long.valueOf(j10);
            return this;
        }
    }

    @Override // f5.e
    int b() {
        return this.f13334d;
    }

    @Override // f5.e
    long c() {
        return this.f13335e;
    }

    @Override // f5.e
    int d() {
        return this.f13333c;
    }

    @Override // f5.e
    int e() {
        return this.f13336f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f13332b == eVar.f() && this.f13333c == eVar.d() && this.f13334d == eVar.b() && this.f13335e == eVar.c() && this.f13336f == eVar.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // f5.e
    long f() {
        return this.f13332b;
    }

    public int hashCode() {
        long j10 = this.f13332b;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f13333c) * 1000003) ^ this.f13334d) * 1000003;
        long j11 = this.f13335e;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f13336f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f13332b + ", loadBatchSize=" + this.f13333c + ", criticalSectionEnterTimeoutMs=" + this.f13334d + ", eventCleanUpAge=" + this.f13335e + ", maxBlobByteSizePerRow=" + this.f13336f + "}";
    }

    private a(long j10, int i10, int i11, long j11, int i12) {
        this.f13332b = j10;
        this.f13333c = i10;
        this.f13334d = i11;
        this.f13335e = j11;
        this.f13336f = i12;
    }
}
